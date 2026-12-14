package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity;

import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.entity.InsumoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.entity.PecaJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.servicos.infra.persistence.entity.ServicoJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@ToString(exclude = {"orcamento", "peca", "insumo", "servico"})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "itens_orcamento")
public class ItemOrcamentoJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "orcamento_id", nullable = false)
    private OrcamentoJpaEntity orcamento;

    @Column(name = "tipo_item", nullable = false, length = 20)
    private String tipoItem;

    @Column(name = "item_id", nullable = false)
    private UUID itemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", referencedColumnName = "id", insertable = false, updatable = false)
    private PecaJpaEntity peca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", referencedColumnName = "id", insertable = false, updatable = false)
    private InsumoJpaEntity insumo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", referencedColumnName = "id", insertable = false, updatable = false)
    private ServicoJpaEntity servico;

    @Column(name = "descricao", nullable = false, length = 500)
    private String descricao;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "valor_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorUnitario;

    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    public boolean isServico() {
        return "SERVICO".equals(tipoItem);
    }

    public boolean isPeca() {
        return "PECA".equals(tipoItem);
    }

    public boolean isInsumo() {
        return "INSUMO".equals(tipoItem);
    }

    public Object getItemRelacionado() {
        if (isPeca()) {
            return peca;
        } else if (isInsumo()) {
            return insumo;
        } else if (isServico()) {
            return servico;
        }
        return null;
    }

    public UUID getOrcamentoId() {
        return orcamento != null ? orcamento.getId() : null;
    }

    public UUID getItemId() {
        return itemId;
    }
}
