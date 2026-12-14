package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;

public interface CriarPecaUseCase {
    PecaResponseDTO execute(PecaRequestDTO request);
}
