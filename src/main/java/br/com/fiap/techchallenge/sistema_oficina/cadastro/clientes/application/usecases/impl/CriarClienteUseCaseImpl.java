package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.CriarClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CriarClienteUseCaseImpl implements CriarClienteUseCase {
    private final ClienteRepository repository;

    public CriarClienteUseCaseImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Cliente execute(ClienteRequestDTO request) {
        Cliente novo = Cliente.criarNovo(request.nome(), request.email(), request.telefone(), request.cpf(), request.cnpj());
        return repository.salvar(novo);
    }
}
