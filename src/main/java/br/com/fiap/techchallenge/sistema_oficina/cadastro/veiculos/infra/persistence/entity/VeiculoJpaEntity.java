package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.entity;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@ToString(exclude = {"cliente"})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "veiculos")
public class VeiculoJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteJpaEntity cliente;

    @Column(name = "placa", nullable = false, length = 10, unique = true)
    private String placa;

    @Column(name = "marca", nullable = false, length = 50)
    private String marca;

    @Column(name = "modelo", nullable = false, length = 50)
    private String modelo;

    @Column(name = "ano", nullable = false)
    private Integer ano;

    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "dt_atualizacao")
    private LocalDateTime dtAtualizacao;

    @Column(name = "dt_exclusao")
    private LocalDateTime dtExclusao;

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

    public UUID getClienteId() {
        return cliente != null ? cliente.getId() : null;
    }
}
