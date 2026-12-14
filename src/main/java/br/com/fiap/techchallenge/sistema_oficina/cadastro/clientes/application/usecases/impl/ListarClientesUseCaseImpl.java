package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl;

import java.util.List;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.ListarClientesUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;

@Service
public class ListarClientesUseCaseImpl implements ListarClientesUseCase {
    private final ClienteRepository repository;

    public ListarClientesUseCaseImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Cliente> execute() {
        return repository.listarTodos();
    }
}
