package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.EstoqueException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoMovimentacao;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
public class MovimentacaoEstoque {

    private final UUID id;
    private final UUID itemId;
    private final TipoItem tipoItem;
    private final TipoMovimentacao tipoMovimentacao;
    private final Integer quantidade;
    private final Integer quantidadeAnterior;
    private final Integer quantidadeAtual;
    private final String observacao;
    private final LocalDateTime dtMovimentacao;

    private MovimentacaoEstoque(UUID id,
                                 UUID itemId,
                                 TipoItem tipoItem,
                                 TipoMovimentacao tipoMovimentacao,
                                 Integer quantidade,
                                 Integer quantidadeAnterior,
                                 Integer quantidadeAtual,
                                 String observacao,
                                 LocalDateTime dtMovimentacao) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.itemId = Objects.requireNonNull(itemId, "itemId é obrigatório");
        this.tipoItem = Objects.requireNonNull(tipoItem, "tipoItem é obrigatório");
        this.tipoMovimentacao = Objects.requireNonNull(tipoMovimentacao, "tipoMovimentacao é obrigatório");
        this.quantidade = Objects.requireNonNull(quantidade, "quantidade é obrigatória");
        this.quantidadeAnterior = Objects.requireNonNull(quantidadeAnterior, "quantidadeAnterior é obrigatória");
        this.quantidadeAtual = Objects.requireNonNull(quantidadeAtual, "quantidadeAtual é obrigatória");
        this.observacao = observacao;
        this.dtMovimentacao = Objects.requireNonNull(dtMovimentacao, "dtMovimentacao é obrigatória");
    }

    public static MovimentacaoEstoque registrarEntrada(UUID itemId,
                                                        TipoItem tipoItem,
                                                        Integer quantidade,
                                                        Integer quantidadeAnterior,
                                                        String observacao) {
        validarQuantidade(quantidade);
        Integer quantidadeAtual = quantidadeAnterior + quantidade;

        return new MovimentacaoEstoque(
                UUID.randomUUID(),
                itemId,
                tipoItem,
                TipoMovimentacao.ENTRADA,
                quantidade,
                quantidadeAnterior,
                quantidadeAtual,
                observacao,
                LocalDateTime.now()
        );
    }

    public static MovimentacaoEstoque registrarSaida(UUID itemId,
                                                      TipoItem tipoItem,
                                                      Integer quantidade,
                                                      Integer quantidadeAnterior,
                                                      String observacao) {
        validarQuantidade(quantidade);
        if (quantidadeAnterior < quantidade) {
            throw new EstoqueException("Estoque insuficiente para saída. Disponível: " + quantidadeAnterior);
        }
        Integer quantidadeAtual = quantidadeAnterior - quantidade;

        return new MovimentacaoEstoque(
                UUID.randomUUID(),
                itemId,
                tipoItem,
                TipoMovimentacao.SAIDA,
                quantidade,
                quantidadeAnterior,
                quantidadeAtual,
                observacao,
                LocalDateTime.now()
        );
    }

    public static MovimentacaoEstoque reconstituir(UUID id,
                                                    UUID itemId,
                                                    TipoItem tipoItem,
                                                    TipoMovimentacao tipoMovimentacao,
                                                    Integer quantidade,
                                                    Integer quantidadeAnterior,
                                                    Integer quantidadeAtual,
                                                    String observacao,
                                                    LocalDateTime dtMovimentacao) {
        return new MovimentacaoEstoque(
                id,
                itemId,
                tipoItem,
                tipoMovimentacao,
                quantidade,
                quantidadeAnterior,
                quantidadeAtual,
                observacao,
                dtMovimentacao
        );
    }

    private static void validarQuantidade(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new EstoqueException("Quantidade deve ser maior que zero");
        }
    }

    public boolean isEntrada() {
        return TipoMovimentacao.ENTRADA.equals(this.tipoMovimentacao);
    }

    public boolean isSaida() {
        return TipoMovimentacao.SAIDA.equals(this.tipoMovimentacao);
    }
}
