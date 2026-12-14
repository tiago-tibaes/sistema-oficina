package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Getter
public class Orcamento {

    private final UUID id;
    private final UUID ordemServicoId;
    private final UUID clienteId;
    private StatusOrcamento status;
    private BigDecimal valorTotal;
    private LocalDateTime validoAte;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtEnvio;
    private LocalDateTime dtResposta;

    private final List<ItemOrcamento> itens;
    private final List<Autorizacao> autorizacoes;

    private Orcamento(UUID id,
                      UUID ordemServicoId,
                      UUID clienteId,
                      StatusOrcamento status,
                      BigDecimal valorTotal,
                      LocalDateTime validoAte,
                      LocalDateTime dtCriacao,
                      LocalDateTime dtAtualizacao,
                      LocalDateTime dtEnvio,
                      LocalDateTime dtResposta,
                      List<ItemOrcamento> itens,
                      List<Autorizacao> autorizacoes) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.ordemServicoId = Objects.requireNonNull(ordemServicoId, "ordemServicoId é obrigatório");
        this.clienteId = Objects.requireNonNull(clienteId, "clienteId é obrigatório");
        this.status = Objects.requireNonNull(status, "status é obrigatório");
        this.valorTotal = valorTotal != null ? valorTotal : BigDecimal.ZERO;
        this.validoAte = validoAte;
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtEnvio = dtEnvio;
        this.dtResposta = dtResposta;
        this.itens = itens != null ? new ArrayList<>(itens) : new ArrayList<>();
        this.autorizacoes = autorizacoes != null ? new ArrayList<>(autorizacoes) : new ArrayList<>();
    }

    public static Orcamento criar(UUID ordemServicoId, UUID clienteId) {
        return new Orcamento(
                UUID.randomUUID(),
                ordemServicoId,
                clienteId,
                StatusOrcamento.RASCUNHO,
                BigDecimal.ZERO,
                null,
                LocalDateTime.now(),
                null,
                null,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );
    }

    public static Orcamento reconstituir(UUID id,
                                          UUID ordemServicoId,
                                          UUID clienteId,
                                          StatusOrcamento status,
                                          BigDecimal valorTotal,
                                          LocalDateTime validoAte,
                                          LocalDateTime dtCriacao,
                                          LocalDateTime dtAtualizacao,
                                          LocalDateTime dtEnvio,
                                          LocalDateTime dtResposta,
                                          List<ItemOrcamento> itens,
                                          List<Autorizacao> autorizacoes) {
        return new Orcamento(id, ordemServicoId, clienteId, status, valorTotal, validoAte,
                dtCriacao, dtAtualizacao, dtEnvio, dtResposta, itens, autorizacoes);
    }

    public ItemOrcamento adicionarItem(String tipoItem, UUID itemId, String descricao,
                                        Integer quantidade, BigDecimal valorUnitario) {
        if (!isEditavel()) {
            throw new OrcamentoException("Orçamento não pode ser alterado no status atual: " + status);
        }

        ItemOrcamento item = ItemOrcamento.criar(this.id, tipoItem, itemId, descricao, quantidade, valorUnitario);
        this.itens.add(item);
        recalcularValorTotal();
        this.dtAtualizacao = LocalDateTime.now();
        return item;
    }

    public void removerItem(UUID itemId) {
        if (!isEditavel()) {
            throw new OrcamentoException("Orçamento não pode ser alterado no status atual: " + status);
        }

        boolean removed = this.itens.removeIf(item -> item.getId().equals(itemId));
        if (!removed) {
            throw new OrcamentoException("Item não encontrado no orçamento");
        }
        recalcularValorTotal();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public List<ItemOrcamento> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public List<Autorizacao> getAutorizacoes() {
        return Collections.unmodifiableList(autorizacoes);
    }

    private void recalcularValorTotal() {
        this.valorTotal = itens.stream()
                .map(ItemOrcamento::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void enviarParaAprovacao() {
        enviarParaAprovacao(7);
    }

    public void enviarParaAprovacao(int diasValidade) {
        if (status != StatusOrcamento.RASCUNHO) {
            throw new OrcamentoException("Apenas orçamentos em RASCUNHO podem ser enviados para aprovação");
        }
        if (itens.isEmpty()) {
            throw new OrcamentoException("Orçamento deve ter pelo menos um item para ser enviado");
        }

        this.status = StatusOrcamento.ENVIADO;
        this.validoAte = LocalDateTime.now().plusDays(diasValidade);
        this.dtEnvio = LocalDateTime.now();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public Autorizacao aprovar(UUID clienteId, String observacao) {
        validarClienteAutorizado(clienteId);
        validarPodeSerRespondido();

        Autorizacao autorizacao = Autorizacao.aprovar(this.id, clienteId, observacao);
        this.autorizacoes.add(autorizacao);
        this.status = StatusOrcamento.APROVADO;
        this.dtResposta = LocalDateTime.now();
        this.dtAtualizacao = LocalDateTime.now();
        return autorizacao;
    }

    public Autorizacao rejeitar(UUID clienteId, String motivo) {
        validarClienteAutorizado(clienteId);
        validarPodeSerRespondido();

        Autorizacao autorizacao = Autorizacao.rejeitar(this.id, clienteId, motivo);
        this.autorizacoes.add(autorizacao);
        this.status = StatusOrcamento.REJEITADO;
        this.dtResposta = LocalDateTime.now();
        this.dtAtualizacao = LocalDateTime.now();
        return autorizacao;
    }

    public void cancelar() {
        if (status == StatusOrcamento.APROVADO) {
            throw new OrcamentoException("Orçamento aprovado não pode ser cancelado");
        }
        this.status = StatusOrcamento.CANCELADO;
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void verificarExpiracao() {
        if (status == StatusOrcamento.ENVIADO && validoAte != null && LocalDateTime.now().isAfter(validoAte)) {
            this.status = StatusOrcamento.EXPIRADO;
            this.dtAtualizacao = LocalDateTime.now();
        }
    }

    private void validarClienteAutorizado(UUID clienteId) {
        if (!this.clienteId.equals(clienteId)) {
            throw new OrcamentoException("Cliente não autorizado para este orçamento");
        }
    }

    private void validarPodeSerRespondido() {
        if (status != StatusOrcamento.ENVIADO) {
            throw new OrcamentoException("Orçamento não está aguardando aprovação. Status atual: " + status);
        }
        verificarExpiracao();
        if (status == StatusOrcamento.EXPIRADO) {
            throw new OrcamentoException("Orçamento expirou em " + validoAte);
        }
    }

    public boolean isEditavel() {
        return status == StatusOrcamento.RASCUNHO;
    }

    public boolean isAguardandoAprovacao() {
        return status == StatusOrcamento.ENVIADO;
    }

    public boolean isAprovado() {
        return status == StatusOrcamento.APROVADO;
    }

    public boolean isRejeitado() {
        return status == StatusOrcamento.REJEITADO;
    }

    public boolean isExpirado() {
        verificarExpiracao();
        return status == StatusOrcamento.EXPIRADO;
    }

    public boolean isCancelado() {
        return status == StatusOrcamento.CANCELADO;
    }

    public boolean isFinalizado() {
        return isAprovado() || isRejeitado() || isExpirado() || isCancelado();
    }

    public Optional<Autorizacao> getUltimaAutorizacao() {
        if (autorizacoes.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(autorizacoes.get(autorizacoes.size() - 1));
    }
}
