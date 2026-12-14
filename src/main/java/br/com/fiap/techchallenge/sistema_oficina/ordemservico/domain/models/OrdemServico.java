package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.StatusOrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;

public class OrdemServico {

    private final UUID id;
    private final UUID clienteId;
    private final UUID veiculoId;
    private String descricao;
    private BigDecimal valorTotal;
    private StatusOrdemServico status;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtExclusao;

    private LocalDateTime dtInicioExecucao;
    private LocalDateTime dtFimExecucao;

    private final List<ItemOrdemServico> itens;

    private OrdemServico(UUID id, UUID clienteId, UUID veiculoId, String descricao,
                         BigDecimal valorTotal, StatusOrdemServico status,
                         LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao,
                         LocalDateTime dtInicioExecucao, LocalDateTime dtFimExecucao,
                         List<ItemOrdemServico> itens) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.clienteId = Objects.requireNonNull(clienteId, "clienteId é obrigatório");
        this.veiculoId = Objects.requireNonNull(veiculoId, "veiculoId é obrigatório");
        setDescricao(descricao);
        this.valorTotal = validarValorTotal(valorTotal);
        this.status = Objects.requireNonNull(status, "status é obrigatório");
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtExclusao = dtExclusao;
        this.dtInicioExecucao = dtInicioExecucao;
        this.dtFimExecucao = dtFimExecucao;
        this.itens = itens != null ? new ArrayList<>(itens) : new ArrayList<>();
    }

    public static OrdemServico criarNova(UUID clienteId, UUID veiculoId, String descricao) {
        return new OrdemServico(
            UUID.randomUUID(),
            clienteId,
            veiculoId,
            descricao,
            BigDecimal.ZERO,
            StatusOrdemServico.recebida(),
            LocalDateTime.now(),
            null,
            null,
            null,
            null,
            new ArrayList<>()
        );
    }

    @Deprecated
    public static OrdemServico criarNova(UUID clienteId, UUID veiculoId, String descricao, BigDecimal valorTotal) {
        return new OrdemServico(
            UUID.randomUUID(),
            clienteId,
            veiculoId,
            descricao,
            valorTotal,
            StatusOrdemServico.recebida(),
            LocalDateTime.now(),
            null,
            null,
            null,
            null,
            new ArrayList<>()
        );
    }

    public static OrdemServico reconstituir(UUID id, UUID clienteId, UUID veiculoId, String descricao,
                                            BigDecimal valorTotal, String status,
                                            LocalDateTime dtCriacao, LocalDateTime dtAtualizacao,
                                            LocalDateTime dtExclusao) {
        return new OrdemServico(
            id,
            clienteId,
            veiculoId,
            descricao,
            valorTotal,
            StatusOrdemServico.criar(status),
            dtCriacao,
            dtAtualizacao,
            dtExclusao,
            null,
            null,
            new ArrayList<>()
        );
    }

    public static OrdemServico reconstituir(UUID id, UUID clienteId, UUID veiculoId, String descricao,
                                            BigDecimal valorTotal, String status,
                                            LocalDateTime dtCriacao, LocalDateTime dtAtualizacao,
                                            LocalDateTime dtExclusao,
                                            LocalDateTime dtInicioExecucao, LocalDateTime dtFimExecucao,
                                            List<ItemOrdemServico> itens) {
        return new OrdemServico(
            id,
            clienteId,
            veiculoId,
            descricao,
            valorTotal,
            StatusOrdemServico.criar(status),
            dtCriacao,
            dtAtualizacao,
            dtExclusao,
            dtInicioExecucao,
            dtFimExecucao,
            itens
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getClienteId() {
        return clienteId;
    }

    public UUID getVeiculoId() {
        return veiculoId;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public StatusOrdemServico getStatus() {
        return status;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public LocalDateTime getDtAtualizacao() {
        return dtAtualizacao;
    }

    public LocalDateTime getDtExclusao() {
        return dtExclusao;
    }

    public boolean isAtiva() {
        return dtExclusao == null;
    }

    public void atualizarDescricao(String descricao) {
        setDescricao(descricao);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void atualizarValorTotal(BigDecimal valorTotal) {
        setValorTotal(valorTotal);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void iniciarDiagnostico() {
        if (!StatusOrdemServico.RECEBIDA.equals(status.getValor())) {
            throw new DomainException("Apenas OS com status RECEBIDA pode iniciar diagnóstico");
        }
        this.status = StatusOrdemServico.emDiagnostico();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void aguardarAprovacao() {
        if (!StatusOrdemServico.EM_DIAGNOSTICO.equals(status.getValor())) {
            throw new DomainException("Apenas OS com status EM_DIAGNOSTICO pode aguardar aprovação");
        }
        this.status = StatusOrdemServico.aguardandoAprovacao();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void iniciarExecucao() {
        if (!StatusOrdemServico.AGUARDANDO_APROVACAO.equals(status.getValor())) {
            throw new DomainException("Apenas OS com status AGUARDANDO_APROVACAO pode iniciar execução");
        }
        this.status = StatusOrdemServico.emExecucao();
        this.dtInicioExecucao = LocalDateTime.now();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void finalizar() {
        if (!StatusOrdemServico.EM_EXECUCAO.equals(status.getValor())) {
            throw new DomainException("Apenas OS com status EM_EXECUCAO pode ser finalizada");
        }
        this.status = StatusOrdemServico.finalizada();
        this.dtFimExecucao = LocalDateTime.now();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void entregar() {
        if (!StatusOrdemServico.FINALIZADA.equals(status.getValor())) {
            throw new DomainException("Apenas OS com status FINALIZADA pode ser entregue");
        }
        this.status = StatusOrdemServico.entregue();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void excluir() {
        this.dtExclusao = LocalDateTime.now();
    }

    public void restaurar() {
        this.dtExclusao = null;
    }

    private void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DomainException("Descrição não pode ser vazia");
        }
        this.descricao = descricao.trim();
    }

    private BigDecimal validarValorTotal(BigDecimal valorTotal) {
        if (valorTotal == null) {
            return BigDecimal.ZERO;
        }
        if (valorTotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("Valor total não pode ser negativo");
        }
        return valorTotal;
    }

    private void setValorTotal(BigDecimal valorTotal) {
        if (valorTotal == null) {
            throw new DomainException("Valor total não pode ser nulo");
        }
        if (valorTotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("Valor total não pode ser negativo");
        }
        this.valorTotal = valorTotal;
    }

    public ItemOrdemServico adicionarItem(TipoItemOS tipoItem, UUID itemId, String descricao,
                                           Integer quantidade, BigDecimal valorUnitario) {
        if (!StatusOrdemServico.RECEBIDA.equals(status.getValor()) &&
            !StatusOrdemServico.EM_DIAGNOSTICO.equals(status.getValor())) {
            throw new DomainException("Só é possível adicionar itens em OS com status RECEBIDA ou EM_DIAGNOSTICO");
        }

        ItemOrdemServico item = ItemOrdemServico.criar(
            this.id, tipoItem, itemId, descricao, quantidade, valorUnitario
        );
        this.itens.add(item);
        recalcularValorTotal();
        this.dtAtualizacao = LocalDateTime.now();
        return item;
    }

    public void adicionarItem(ItemOrdemServico item) {
        if (item == null) {
            throw new DomainException("Item não pode ser nulo");
        }
        this.itens.add(item);
        recalcularValorTotal();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void removerItem(UUID itemId) {
        if (!StatusOrdemServico.RECEBIDA.equals(status.getValor()) &&
            !StatusOrdemServico.EM_DIAGNOSTICO.equals(status.getValor())) {
            throw new DomainException("Só é possível remover itens em OS com status RECEBIDA ou EM_DIAGNOSTICO");
        }

        boolean removed = this.itens.removeIf(item -> item.getId().equals(itemId));
        if (!removed) {
            throw new DomainException("Item não encontrado na OS");
        }
        recalcularValorTotal();
        this.dtAtualizacao = LocalDateTime.now();
    }

    public List<ItemOrdemServico> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public void recalcularValorTotal() {
        this.valorTotal = itens.stream()
            .map(ItemOrdemServico::getValorTotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public LocalDateTime getDtInicioExecucao() {
        return dtInicioExecucao;
    }

    public LocalDateTime getDtFimExecucao() {
        return dtFimExecucao;
    }

    public Long getTempoExecucaoMinutos() {
        if (dtInicioExecucao == null || dtFimExecucao == null) {
            return null;
        }
        return Duration.between(dtInicioExecucao, dtFimExecucao).toMinutes();
    }

    public boolean isAguardandoAprovacao() {
        return StatusOrdemServico.AGUARDANDO_APROVACAO.equals(status.getValor());
    }

    public boolean isFinalizada() {
        return StatusOrdemServico.FINALIZADA.equals(status.getValor()) ||
               StatusOrdemServico.ENTREGUE.equals(status.getValor());
    }

    public boolean possuiItens() {
        return !itens.isEmpty();
    }
}
