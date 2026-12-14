package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;

import java.util.UUID;

public interface BuscarPecaPorIdUseCase {
    PecaResponseDTO execute(UUID id);
}
