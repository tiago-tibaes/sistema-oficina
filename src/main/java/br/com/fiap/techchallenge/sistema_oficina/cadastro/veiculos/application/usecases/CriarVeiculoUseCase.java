package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

public interface CriarVeiculoUseCase {
    Veiculo execute(VeiculoRequestDTO request);
}
