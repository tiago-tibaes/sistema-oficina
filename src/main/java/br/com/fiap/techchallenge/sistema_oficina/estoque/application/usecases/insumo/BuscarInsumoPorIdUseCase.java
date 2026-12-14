package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;

import java.util.UUID;

public interface BuscarInsumoPorIdUseCase {
    InsumoResponseDTO execute(UUID id);
}
