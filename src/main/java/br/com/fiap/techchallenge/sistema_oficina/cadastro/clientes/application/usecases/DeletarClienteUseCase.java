package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases;

import java.util.UUID;

public interface DeletarClienteUseCase {
    void execute(UUID id);
}
