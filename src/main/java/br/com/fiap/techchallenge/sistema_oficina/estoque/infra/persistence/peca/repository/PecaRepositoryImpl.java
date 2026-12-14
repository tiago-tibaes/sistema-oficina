package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.mapper.PecaMapper;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.entity.PecaJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Primary
@Repository
public class PecaRepositoryImpl implements PecaRepository {

    private final PecaJpaRepository jpaRepository;
    private final PecaMapper mapper;

    public PecaRepositoryImpl(PecaJpaRepository jpaRepository, PecaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Peca salvar(Peca peca) {
        PecaJpaEntity entity = jpaRepository.findById(peca.getId())
                .orElseGet(() -> mapper.toNewEntity(peca));

        mapper.updateEntity(entity, peca);
        PecaJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Peca> buscarPorId(UUID id) {
        return jpaRepository.findByIdAndDtExclusaoIsNull(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Peca> listarTodos() {
        return jpaRepository.findAllByDtExclusaoIsNull().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletar(UUID id) {
        jpaRepository.deleteById(id);
    }
}
