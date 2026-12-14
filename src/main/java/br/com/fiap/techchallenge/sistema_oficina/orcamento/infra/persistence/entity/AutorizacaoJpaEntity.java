package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@ToString(exclude = {"orcamento", "cliente"})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "autorizacoes_orcamento")
public class AutorizacaoJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "orcamento_id", nullable = false)
    private OrcamentoJpaEntity orcamento;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteJpaEntity cliente;

    @Column(name = "tipo", nullable = false, length = 20)
    private String tipo;

    @Column(name = "observacao", length = 1000)
    private String observacao;

    @Column(name = "dt_autorizacao", nullable = false)
    private LocalDateTime dtAutorizacao;

    public UUID getOrcamentoId() {
        return orcamento != null ? orcamento.getId() : null;
    }

    public UUID getClienteId() {
        return cliente != null ? cliente.getId() : null;
    }
}
