package br.com.fiap.techchallenge.sistema_oficina.estoque.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.entity.PecaJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class PecaMapper {

    public void updateEntity(PecaJpaEntity entity, Peca peca) {
        if (peca == null || entity == null) {
            return;
        }

        entity.setNome(peca.getNome().getValor());
        entity.setMarca(peca.getMarca().getValor());
        entity.setDescricao(peca.getDescricao().getValor());
        entity.setModelo(peca.getModelo().getValor());
        entity.setAno(peca.getAno().getValor());
        entity.setGarantiaPorKM(peca.getGarantiaPorKM().getValor());
        entity.setGarantiaPorTempo(peca.getGarantiaPorTempo().getValor());
        entity.setCategoria(peca.getCategoria().getValor());
        entity.setCodigo(peca.getCodigo().getValor());
        entity.setQuantidade(peca.getQuantidade().getValor());
        entity.setDtCriacao(peca.getDtCriacao());
        entity.setDtAtualizacao(peca.getDtAtualizacao());
        entity.setDtExclusao(peca.getDtExclusao());
    }

    public PecaJpaEntity toNewEntity(Peca peca) {
        if (peca == null) {
            return null;
        }

        return PecaJpaEntity.builder()
                .nome(peca.getNome().getValor())
                .marca(peca.getMarca().getValor())
                .descricao(peca.getDescricao().getValor())
                .modelo(peca.getModelo().getValor())
                .ano(peca.getAno().getValor())
                .garantiaPorKM(peca.getGarantiaPorKM().getValor())
                .garantiaPorTempo(peca.getGarantiaPorTempo().getValor())
                .categoria(peca.getCategoria().getValor())
                .codigo(peca.getCodigo().getValor())
                .quantidade(peca.getQuantidade().getValor())
                .dtCriacao(peca.getDtCriacao())
                .dtAtualizacao(peca.getDtAtualizacao())
                .dtExclusao(peca.getDtExclusao())
                .build();
    }

    public Peca toDomain(PecaJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Peca.reconstituir(
                entity.getId(),
                entity.getNome(),
                entity.getMarca(),
                entity.getDescricao(),
                entity.getModelo(),
                entity.getAno(),
                entity.getGarantiaPorKM(),
                entity.getGarantiaPorTempo(),
                entity.getCategoria(),
                entity.getCodigo(),
                entity.getQuantidade(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtExclusao()
        );
    }
}
