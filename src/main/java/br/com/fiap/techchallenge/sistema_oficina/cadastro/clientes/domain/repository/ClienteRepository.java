package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;

public interface ClienteRepository {
    Cliente salvar(Cliente cliente);
    Optional<Cliente> buscarPorId(UUID id);
    List<Cliente> listarTodos();
    void deletar(UUID id);
}
