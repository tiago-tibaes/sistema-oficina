package br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.entity.VeiculoJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@ToString(exclude = {"itens", "cliente", "veiculo"})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ordens_servico")
public class OrdemServicoJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteJpaEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "veiculo_id", nullable = false)
    private VeiculoJpaEntity veiculo;

    @Column(name = "descricao", nullable = false, length = 500)
    private String descricao;

    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "dt_atualizacao")
    private LocalDateTime dtAtualizacao;

    @Column(name = "dt_exclusao")
    private LocalDateTime dtExclusao;

    @Column(name = "dt_inicio_execucao")
    private LocalDateTime dtInicioExecucao;

    @Column(name = "dt_fim_execucao")
    private LocalDateTime dtFimExecucao;

    @OneToMany(mappedBy = "ordemServico", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ItemOrdemServicoJpaEntity> itens = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (dtCriacao == null) {
            dtCriacao = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void preUpdate() {
        dtAtualizacao = LocalDateTime.now();
    }

    public void adicionarItem(ItemOrdemServicoJpaEntity item) {
        if (itens == null) {
            itens = new ArrayList<>();
        }
        itens.add(item);
        item.setOrdemServico(this);
    }

    public void removerItem(ItemOrdemServicoJpaEntity item) {
        if (itens != null) {
            itens.remove(item);
            item.setOrdemServico(null);
        }
    }

    public UUID getClienteId() {
        return cliente != null ? cliente.getId() : null;
    }

    public UUID getVeiculoId() {
        return veiculo != null ? veiculo.getId() : null;
    }
}
