package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.ItemOrdemServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;

import java.util.UUID;

public interface AdicionarItemOrdemServicoUseCase {
    OrdemServicoResponseDTO execute(UUID ordemServicoId, ItemOrdemServicoRequestDTO request);
}
