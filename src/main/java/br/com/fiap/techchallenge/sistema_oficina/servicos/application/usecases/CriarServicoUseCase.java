package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;

public interface CriarServicoUseCase {
    ServicoResponseDTO execute(ServicoRequestDTO request);
}
