package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;

public interface CriarClienteUseCase {
    Cliente execute(ClienteRequestDTO request);
}
