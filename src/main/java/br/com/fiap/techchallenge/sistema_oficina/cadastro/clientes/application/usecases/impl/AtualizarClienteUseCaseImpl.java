package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.AtualizarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AtualizarClienteUseCaseImpl implements AtualizarClienteUseCase {
    private final ClienteRepository repository;

    public AtualizarClienteUseCaseImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Cliente execute(UUID id, ClienteRequestDTO request) {
        Cliente existente = repository.buscarPorId(id)
                .orElseThrow(() -> new DomainException("Cliente não encontrado"));

        existente.atualizarDados(request.nome(), request.email(), request.telefone());

        return repository.salvar(existente);
    }
}
