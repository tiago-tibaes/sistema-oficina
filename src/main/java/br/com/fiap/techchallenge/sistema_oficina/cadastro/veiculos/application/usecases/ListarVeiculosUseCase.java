package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases;

import java.util.List;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

public interface ListarVeiculosUseCase {
    List<Veiculo> execute();
}
