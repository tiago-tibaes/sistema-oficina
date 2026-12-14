package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;

import java.util.UUID;

public interface AtualizarServicoUseCase {
    ServicoResponseDTO execute(UUID id, ServicoRequestDTO request);
}
