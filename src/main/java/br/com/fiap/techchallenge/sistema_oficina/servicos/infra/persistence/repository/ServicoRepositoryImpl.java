package br.com.fiap.techchallenge.sistema_oficina.servicos.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.mapper.ServicoMapper;
import br.com.fiap.techchallenge.sistema_oficina.servicos.infra.persistence.entity.ServicoJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Primary
@Repository
public class ServicoRepositoryImpl implements ServicoRepository {

    private final ServicoJpaRepository jpaRepository;
    private final ServicoMapper mapper;

    public ServicoRepositoryImpl(ServicoJpaRepository jpaRepository, ServicoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Servico salvar(Servico servico) {
        ServicoJpaEntity entity = jpaRepository.findById(servico.getId())
                .orElseGet(() -> mapper.toNewEntity(servico));

        mapper.updateEntity(entity, servico);
        ServicoJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Servico> buscarPorId(UUID id) {
        return jpaRepository.findByIdAndDtExclusaoIsNull(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Servico> listarTodos() {
        return jpaRepository.findAllByDtExclusaoIsNull().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletar(UUID id) {
        jpaRepository.deleteById(id);
    }
}
