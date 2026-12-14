package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.BuscarClientePorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import org.springframework.stereotype.Service;

@Service
public class BuscarClientePorIdUseCaseImpl implements BuscarClientePorIdUseCase {
    private final ClienteRepository repository;

    public BuscarClientePorIdUseCaseImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cliente execute(UUID id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new DomainException("Cliente não encontrado"));
    }
}
