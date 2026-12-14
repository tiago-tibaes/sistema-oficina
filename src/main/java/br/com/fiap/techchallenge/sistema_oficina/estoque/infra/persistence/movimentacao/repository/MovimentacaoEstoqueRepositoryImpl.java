package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.movimentacao.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao.MovimentacaoEstoque;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.MovimentacaoEstoqueRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.mapper.MovimentacaoEstoqueMapper;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.movimentacao.entity.MovimentacaoEstoqueJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Primary
@Repository
public class MovimentacaoEstoqueRepositoryImpl implements MovimentacaoEstoqueRepository {

    private final MovimentacaoEstoqueJpaRepository jpaRepository;
    private final MovimentacaoEstoqueMapper mapper;

    public MovimentacaoEstoqueRepositoryImpl(MovimentacaoEstoqueJpaRepository jpaRepository,
                                              MovimentacaoEstoqueMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public MovimentacaoEstoque salvar(MovimentacaoEstoque movimentacao) {
        MovimentacaoEstoqueJpaEntity entity = jpaRepository.findById(movimentacao.getId())
                .orElseGet(() -> mapper.toNewEntity(movimentacao));

        mapper.updateEntity(entity, movimentacao);
        MovimentacaoEstoqueJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<MovimentacaoEstoque> buscarPorId(UUID id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<MovimentacaoEstoque> listarPorItem(UUID itemId, TipoItem tipoItem) {
        return jpaRepository.findByItemIdAndTipoItemOrderByDtMovimentacaoDesc(itemId, tipoItem)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<MovimentacaoEstoque> listarTodas() {
        return jpaRepository.findAllByOrderByDtMovimentacaoDesc()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
