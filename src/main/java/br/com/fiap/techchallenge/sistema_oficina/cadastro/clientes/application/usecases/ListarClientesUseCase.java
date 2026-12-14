package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases;

import java.util.List;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;

public interface ListarClientesUseCase {
    List<Cliente> execute();
}
