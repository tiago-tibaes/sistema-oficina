package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

@Getter
public class ItemOrdemServico {

    private final UUID id;
    private final UUID ordemServicoId;
    private final TipoItemOS tipoItem;
    private final UUID itemId;
    private final String descricao;
    private final Integer quantidade;
    private final BigDecimal valorUnitario;
    private final BigDecimal valorTotal;

    private ItemOrdemServico(UUID id,
                              UUID ordemServicoId,
                              TipoItemOS tipoItem,
                              UUID itemId,
                              String descricao,
                              Integer quantidade,
                              BigDecimal valorUnitario) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.ordemServicoId = Objects.requireNonNull(ordemServicoId, "ordemServicoId é obrigatório");
        this.tipoItem = Objects.requireNonNull(tipoItem, "tipoItem é obrigatório");
        this.itemId = Objects.requireNonNull(itemId, "itemId é obrigatório");
        this.descricao = validarDescricao(descricao);
        this.quantidade = validarQuantidade(quantidade);
        this.valorUnitario = validarValorUnitario(valorUnitario);
        this.valorTotal = calcularValorTotal();
    }

    public static ItemOrdemServico criar(UUID ordemServicoId,
                                          TipoItemOS tipoItem,
                                          UUID itemId,
                                          String descricao,
                                          Integer quantidade,
                                          BigDecimal valorUnitario) {
        return new ItemOrdemServico(
                UUID.randomUUID(),
                ordemServicoId,
                tipoItem,
                itemId,
                descricao,
                quantidade,
                valorUnitario
        );
    }

    public static ItemOrdemServico reconstituir(UUID id,
                                                 UUID ordemServicoId,
                                                 TipoItemOS tipoItem,
                                                 UUID itemId,
                                                 String descricao,
                                                 Integer quantidade,
                                                 BigDecimal valorUnitario) {
        return new ItemOrdemServico(
                id,
                ordemServicoId,
                tipoItem,
                itemId,
                descricao,
                quantidade,
                valorUnitario
        );
    }

    private String validarDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DomainException("Descrição do item não pode ser vazia");
        }
        return descricao.trim();
    }

    private Integer validarQuantidade(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new DomainException("Quantidade deve ser maior que zero");
        }
        return quantidade;
    }

    private BigDecimal validarValorUnitario(BigDecimal valorUnitario) {
        if (valorUnitario == null) {
            throw new DomainException("Valor unitário não pode ser nulo");
        }
        if (valorUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("Valor unitário não pode ser negativo");
        }
        return valorUnitario;
    }

    private BigDecimal calcularValorTotal() {
        return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public boolean isServico() {
        return TipoItemOS.SERVICO.equals(tipoItem);
    }

    public boolean isPeca() {
        return TipoItemOS.PECA.equals(tipoItem);
    }

    public boolean isInsumo() {
        return TipoItemOS.INSUMO.equals(tipoItem);
    }
}
