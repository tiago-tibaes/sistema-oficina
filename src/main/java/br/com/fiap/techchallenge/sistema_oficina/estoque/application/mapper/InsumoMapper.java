package br.com.fiap.techchallenge.sistema_oficina.estoque.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.entity.InsumoJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class InsumoMapper {

    public void updateEntity(InsumoJpaEntity entity, Insumo insumo) {
        if (insumo == null || entity == null) {
            return;
        }

        entity.setNome(insumo.getNome().getValor());
        entity.setMarca(insumo.getMarca().getValor());
        entity.setAno(insumo.getAno().getValor());
        entity.setDescricao(insumo.getDescricao().getValor());
        entity.setTipoBase(insumo.getTipoBase().getValor());
        entity.setViscosidade(insumo.getViscosidade().getValor());
        entity.setCodigo(insumo.getCodigo().getValor());
        entity.setEspecificacao(insumo.getEspecificacao().getValor());
        entity.setGarantiaPorTempo(insumo.getGarantiaPorTempo().getValor());
        entity.setQuantidade(insumo.getQuantidade().getValor());
        entity.setDtCriacao(insumo.getDtCriacao());
        entity.setDtAtualizacao(insumo.getDtAtualizacao());
        entity.setDtExclusao(insumo.getDtExclusao());
    }

    public InsumoJpaEntity toNewEntity(Insumo insumo) {
        if (insumo == null) {
            return null;
        }

        return InsumoJpaEntity.builder()
                .nome(insumo.getNome().getValor())
                .marca(insumo.getMarca().getValor())
                .ano(insumo.getAno().getValor())
                .descricao(insumo.getDescricao().getValor())
                .tipoBase(insumo.getTipoBase().getValor())
                .viscosidade(insumo.getViscosidade().getValor())
                .codigo(insumo.getCodigo().getValor())
                .especificacao(insumo.getEspecificacao().getValor())
                .garantiaPorTempo(insumo.getGarantiaPorTempo().getValor())
                .quantidade(insumo.getQuantidade().getValor())
                .dtCriacao(insumo.getDtCriacao())
                .dtAtualizacao(insumo.getDtAtualizacao())
                .dtExclusao(insumo.getDtExclusao())
                .build();
    }

    public Insumo toDomain(InsumoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Insumo.reconstituir(
                entity.getId(),
                entity.getNome(),
                entity.getMarca(),
                entity.getAno(),
                entity.getDescricao(),
                entity.getTipoBase(),
                entity.getViscosidade(),
                entity.getCodigo(),
                entity.getEspecificacao(),
                entity.getGarantiaPorTempo(),
                entity.getQuantidade(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtExclusao()
        );
    }
}
