package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

public interface BuscarVeiculoPorIdUseCase {
    Veiculo execute(UUID id);
}
