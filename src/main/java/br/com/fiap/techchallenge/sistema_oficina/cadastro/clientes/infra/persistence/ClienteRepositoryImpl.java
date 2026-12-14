package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.mapper.ClienteMapper;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.repository.ClienteJpaRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@Primary
public class ClienteRepositoryImpl implements ClienteRepository {

    private final ClienteJpaRepository jpaRepository;
    private final ClienteMapper mapper;

    public ClienteRepositoryImpl(ClienteJpaRepository jpaRepository, ClienteMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Cliente salvar(Cliente cliente) {
        ClienteJpaEntity entity = jpaRepository.findById(cliente.getId())
                .orElseGet(() -> mapper.toNewEntity(cliente));

        mapper.updateEntity(entity, cliente);
        ClienteJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Cliente> buscarPorId(UUID id) {
        return jpaRepository.findByIdAndDtExclusaoIsNull(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Cliente> listarTodos() {
        return jpaRepository.findAllByDtExclusaoIsNull().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deletar(UUID id) {
        jpaRepository.deleteById(id);
    }
}

