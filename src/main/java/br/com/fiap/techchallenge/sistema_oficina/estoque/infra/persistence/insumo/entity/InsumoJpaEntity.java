package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.entity;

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
@Table(name = "insumos")
public class InsumoJpaEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome", length = 100)
    private String nome;

    @Column(name = "marca", nullable = false)
    private String marca;

    @Column(name = "ano", nullable = false)
    private Integer ano;

    @Column(name = "descricao", length = 200)
    private String descricao;

    @Column(name = "tipo_base", length = 50)
    private String tipoBase;

    @Column(name = "viscosidade", length = 50)
    private String viscosidade;

    @Column(name = "codigo", nullable = false)
    private String codigo;

    @Column(name = "especificacao", nullable = false)
    private String especificacao;

    @Column(name = "garantia_tempo", nullable = false)
    private Integer garantiaPorTempo;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "dt_atualizacao")
    private LocalDateTime dtAtualizacao;

    @Column(name = "dt_exclusao")
    private LocalDateTime dtExclusao;

    @Transient
    public Optional<Integer> getQuantidadeInsumos() {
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

