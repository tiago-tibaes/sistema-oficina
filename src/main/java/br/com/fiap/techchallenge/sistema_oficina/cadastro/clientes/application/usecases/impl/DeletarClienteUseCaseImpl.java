package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.DeletarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeletarClienteUseCaseImpl implements DeletarClienteUseCase {
    private final ClienteRepository repository;

    public DeletarClienteUseCaseImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void execute(UUID id) {
        Cliente existente = repository.buscarPorId(id)
                .orElseThrow(() -> new DomainException("Cliente não encontrado"));

        existente.excluir();
        repository.salvar(existente);
    }
}
