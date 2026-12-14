package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@ToString
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pecas")
public class PecaJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome", length = 100)
    private String nome;

    @Column(name = "descricao", length = 200)
    private String descricao;

    @Column(name = "marca", nullable = false)
    private String marca;

    @Column(name = "modelo", nullable = false)
    private String modelo;

    @Column(name = "ano", nullable = false)
    private Integer ano;

    @Column(name = "garantia_km", nullable = false)
    private Integer garantiaPorKM;

    @Column(name = "garantia_tempo", nullable = false)
    private Integer garantiaPorTempo;

    @Column(name = "categoria", nullable = false)
    private String categoria;

    @Column(name = "codigo", nullable = false)
    private String codigo;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "dt_atualizacao")
    private LocalDateTime dtAtualizacao;

    @Column(name = "dt_exclusao")
    private LocalDateTime dtExclusao;

    @Transient
    public Optional<Integer> getQuantidadePecas() {
        return Optional.ofNullable(quantidade);
    }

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
}

