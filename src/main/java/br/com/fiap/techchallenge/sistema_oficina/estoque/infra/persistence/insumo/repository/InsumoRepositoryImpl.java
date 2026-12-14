package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.mapper.InsumoMapper;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.entity.InsumoJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Primary
@Repository
public class InsumoRepositoryImpl implements InsumoRepository {

    private final InsumoJpaRepository jpaRepository;
    private final InsumoMapper mapper;

    public InsumoRepositoryImpl(InsumoJpaRepository jpaRepository, InsumoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Insumo salvar(Insumo insumo) {
        InsumoJpaEntity entity = jpaRepository.findById(insumo.getId())
                .orElseGet(() -> mapper.toNewEntity(insumo));

        mapper.updateEntity(entity, insumo);
        InsumoJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Insumo> buscarPorId(UUID id) {
        return jpaRepository.findByIdAndDtExclusaoIsNull(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Insumo> listarTodos() {
        return jpaRepository.findAllByDtExclusaoIsNull().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletar(UUID id) {
        jpaRepository.deleteById(id);
    }
}
