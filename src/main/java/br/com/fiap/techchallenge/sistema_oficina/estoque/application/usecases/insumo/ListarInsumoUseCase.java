package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;

import java.util.List;

public interface ListarInsumoUseCase {
    List<InsumoResponseDTO> execute();
}
