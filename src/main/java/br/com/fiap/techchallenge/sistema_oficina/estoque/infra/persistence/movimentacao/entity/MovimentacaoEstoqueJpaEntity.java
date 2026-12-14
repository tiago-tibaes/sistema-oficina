package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.movimentacao.entity;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoMovimentacao;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.entity.InsumoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.entity.PecaJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@ToString(exclude = {"peca", "insumo"})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "movimentacoes_estoque")
public class MovimentacaoEstoqueJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "item_id", nullable = false)
    private UUID itemId;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_item", nullable = false, length = 20)
    private TipoItem tipoItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", referencedColumnName = "id", insertable = false, updatable = false)
    private PecaJpaEntity peca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", referencedColumnName = "id", insertable = false, updatable = false)
    private InsumoJpaEntity insumo;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_movimentacao", nullable = false, length = 20)
    private TipoMovimentacao tipoMovimentacao;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "quantidade_anterior", nullable = false)
    private Integer quantidadeAnterior;

    @Column(name = "quantidade_atual", nullable = false)
    private Integer quantidadeAtual;

    @Column(name = "observacao", length = 500)
    private String observacao;

    @Column(name = "dt_movimentacao", nullable = false, updatable = false)
    private LocalDateTime dtMovimentacao;

    @PrePersist
    public void prePersist() {
        if (dtMovimentacao == null) {
            dtMovimentacao = LocalDateTime.now();
        }
    }

    public boolean isPeca() {
        return TipoItem.PECA.equals(tipoItem);
    }

    public boolean isInsumo() {
        return TipoItem.INSUMO.equals(tipoItem);
    }

    public Object getItemRelacionado() {
        if (isPeca()) {
            return peca;
        } else if (isInsumo()) {
            return insumo;
        }
        return null;
    }

    public UUID getItemId() {
        return itemId;
    }
}
