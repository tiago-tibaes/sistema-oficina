package br.com.fiap.techchallenge.sistema_oficina.servicos.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.infra.persistence.entity.ServicoJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class ServicoMapper {

    public void updateEntity(ServicoJpaEntity entity, Servico servico) {
        if (servico == null || entity == null) {
            return;
        }

        entity.setNome(servico.getNome().getValor());
        entity.setDescricao(servico.getDescricao().getValor());
        entity.setPreco(servico.getPreco().getValor());
        entity.setTempoEstimado(servico.getTempoEstimado().getValor());
        entity.setCategoria(servico.getCategoria().getValor());
        entity.setDtCriacao(servico.getDtCriacao());
        entity.setDtAtualizacao(servico.getDtAtualizacao());
        entity.setDtExclusao(servico.getDtExclusao());
    }

    public ServicoJpaEntity toNewEntity(Servico servico) {
        if (servico == null) {
            return null;
        }

        return ServicoJpaEntity.builder()
                .nome(servico.getNome().getValor())
                .descricao(servico.getDescricao().getValor())
                .preco(servico.getPreco().getValor())
                .tempoEstimado(servico.getTempoEstimado().getValor())
                .categoria(servico.getCategoria().getValor())
                .dtCriacao(servico.getDtCriacao())
                .dtAtualizacao(servico.getDtAtualizacao())
                .dtExclusao(servico.getDtExclusao())
                .build();
    }

    public Servico toDomain(ServicoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Servico.reconstituir(
                entity.getId(),
                entity.getNome(),
                entity.getDescricao(),
                entity.getPreco(),
                entity.getTempoEstimado(),
                entity.getCategoria(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtExclusao()
        );
    }
}
