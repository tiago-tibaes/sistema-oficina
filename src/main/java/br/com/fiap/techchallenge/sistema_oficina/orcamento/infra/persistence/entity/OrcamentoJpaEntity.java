package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.OrdemServicoJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@ToString(exclude = {"itens", "autorizacoes", "cliente", "ordemServico"})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orcamentos")
public class OrcamentoJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ordem_servico_id", nullable = false)
    private OrdemServicoJpaEntity ordemServico;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteJpaEntity cliente;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @Column(name = "valido_ate")
    private LocalDateTime validoAte;

    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "dt_atualizacao")
    private LocalDateTime dtAtualizacao;

    @Column(name = "dt_envio")
    private LocalDateTime dtEnvio;

    @Column(name = "dt_resposta")
    private LocalDateTime dtResposta;

    @OneToMany(mappedBy = "orcamento", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ItemOrcamentoJpaEntity> itens = new ArrayList<>();

    @OneToMany(mappedBy = "orcamento", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<AutorizacaoJpaEntity> autorizacoes = new ArrayList<>();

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

    public void adicionarItem(ItemOrcamentoJpaEntity item) {
        if (itens == null) {
            itens = new ArrayList<>();
        }
        itens.add(item);
        item.setOrcamento(this);
    }

    public void removerItem(ItemOrcamentoJpaEntity item) {
        if (itens != null) {
            itens.remove(item);
            item.setOrcamento(null);
        }
    }

    public void adicionarAutorizacao(AutorizacaoJpaEntity autorizacao) {
        if (autorizacoes == null) {
            autorizacoes = new ArrayList<>();
        }
        autorizacoes.add(autorizacao);
        autorizacao.setOrcamento(this);
    }

    public UUID getOrdemServicoId() {
        return ordemServico != null ? ordemServico.getId() : null;
    }

    public UUID getClienteId() {
        return cliente != null ? cliente.getId() : null;
    }
}
