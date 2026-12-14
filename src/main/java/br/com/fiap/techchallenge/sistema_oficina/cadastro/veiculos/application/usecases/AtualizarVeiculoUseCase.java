package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

public interface AtualizarVeiculoUseCase {
    Veiculo execute(UUID id, VeiculoRequestDTO request);
}
