package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;

public interface CriarInsumoUseCase {
    InsumoResponseDTO execute(InsumoRequestDTO request);
}
