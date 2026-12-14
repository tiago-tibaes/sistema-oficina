package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import java.util.UUID;

public interface AtualizarInsumoUseCase {
    InsumoResponseDTO execute(UUID id, InsumoRequestDTO request);
}
