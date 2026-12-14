package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

import java.util.List;
import java.util.UUID;

public interface BuscarVeiculosPorClienteUseCase {
    List<Veiculo> execute(UUID clienteId);
}

