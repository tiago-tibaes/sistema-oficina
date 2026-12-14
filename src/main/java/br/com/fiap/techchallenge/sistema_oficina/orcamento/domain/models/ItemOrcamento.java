package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

@Getter
public class ItemOrcamento {

    private final UUID id;
    private final UUID orcamentoId;
    private final String tipoItem; 
    private final UUID itemId;
    private final String descricao;
    private final Integer quantidade;
    private final BigDecimal valorUnitario;
    private final BigDecimal valorTotal;

    private ItemOrcamento(UUID id,
                          UUID orcamentoId,
                          String tipoItem,
                          UUID itemId,
                          String descricao,
                          Integer quantidade,
                          BigDecimal valorUnitario) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.orcamentoId = Objects.requireNonNull(orcamentoId, "orcamentoId é obrigatório");
        this.tipoItem = validarTipoItem(tipoItem);
        this.itemId = Objects.requireNonNull(itemId, "itemId é obrigatório");
        this.descricao = validarDescricao(descricao);
        this.quantidade = validarQuantidade(quantidade);
        this.valorUnitario = validarValorUnitario(valorUnitario);
        this.valorTotal = calcularValorTotal();
    }

    public static ItemOrcamento criar(UUID orcamentoId,
                                       String tipoItem,
                                       UUID itemId,
                                       String descricao,
                                       Integer quantidade,
                                       BigDecimal valorUnitario) {
        return new ItemOrcamento(
                UUID.randomUUID(),
                orcamentoId,
                tipoItem,
                itemId,
                descricao,
                quantidade,
                valorUnitario
        );
    }

    public static ItemOrcamento reconstituir(UUID id,
                                              UUID orcamentoId,
                                              String tipoItem,
                                              UUID itemId,
                                              String descricao,
                                              Integer quantidade,
                                              BigDecimal valorUnitario) {
        return new ItemOrcamento(id, orcamentoId, tipoItem, itemId, descricao, quantidade, valorUnitario);
    }

    private String validarTipoItem(String tipoItem) {
        if (tipoItem == null || tipoItem.trim().isEmpty()) {
            throw new OrcamentoException("Tipo do item é obrigatório");
        }
        String tipo = tipoItem.trim().toUpperCase();
        if (!tipo.equals("SERVICO") && !tipo.equals("PECA") && !tipo.equals("INSUMO")) {
            throw new OrcamentoException("Tipo do item inválido: " + tipoItem);
        }
        return tipo;
    }

    private String validarDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new OrcamentoException("Descrição do item é obrigatória");
        }
        return descricao.trim();
    }

    private Integer validarQuantidade(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new OrcamentoException("Quantidade deve ser maior que zero");
        }
        return quantidade;
    }

    private BigDecimal validarValorUnitario(BigDecimal valorUnitario) {
        if (valorUnitario == null) {
            throw new OrcamentoException("Valor unitário é obrigatório");
        }
        if (valorUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new OrcamentoException("Valor unitário não pode ser negativo");
        }
        return valorUnitario;
    }

    private BigDecimal calcularValorTotal() {
        return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public boolean isServico() {
        return "SERVICO".equals(tipoItem);
    }

    public boolean isPeca() {
        return "PECA".equals(tipoItem);
    }

    public boolean isInsumo() {
        return "INSUMO".equals(tipoItem);
    }
}
