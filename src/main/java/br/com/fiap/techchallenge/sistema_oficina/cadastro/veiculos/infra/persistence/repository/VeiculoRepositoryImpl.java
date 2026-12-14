package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.mapper.VeiculoMapper;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.entity.VeiculoJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@Primary
public class VeiculoRepositoryImpl implements VeiculoRepository {

    private final VeiculoJpaRepository jpaRepository;
    private final VeiculoMapper mapper;

    public VeiculoRepositoryImpl(VeiculoJpaRepository jpaRepository, VeiculoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Veiculo salvar(Veiculo veiculo) {
        VeiculoJpaEntity entity = jpaRepository.findById(veiculo.getId())
                .orElseGet(() -> mapper.toNewEntity(veiculo));

        mapper.updateEntity(entity, veiculo);
        VeiculoJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Veiculo> buscarPorId(UUID id) {
        return jpaRepository.findByIdAndDtExclusaoIsNull(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Veiculo> listarTodos() {
        return jpaRepository.findAllByDtExclusaoIsNull().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Veiculo> buscarPorClienteId(UUID clienteId) {
        return jpaRepository.findByClienteIdAndDtExclusaoIsNull(clienteId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletar(UUID id) {
        jpaRepository.deleteById(id);
    }
}
