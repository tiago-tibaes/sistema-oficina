package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;

public interface BuscarClientePorIdUseCase {
    Cliente execute(UUID id);
}
