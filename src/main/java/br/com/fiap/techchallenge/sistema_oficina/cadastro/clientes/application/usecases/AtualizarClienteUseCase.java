package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;

public interface AtualizarClienteUseCase {
    Cliente execute(UUID id, ClienteRequestDTO request);
}
