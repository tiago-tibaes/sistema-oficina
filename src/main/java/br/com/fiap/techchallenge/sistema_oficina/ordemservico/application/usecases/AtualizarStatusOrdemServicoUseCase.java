package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;

import java.util.UUID;

public interface AtualizarStatusOrdemServicoUseCase {

    OrdemServicoResponseDTO iniciarDiagnostico(UUID ordemServicoId);

    OrdemServicoResponseDTO aguardarAprovacao(UUID ordemServicoId);

    OrdemServicoResponseDTO iniciarExecucao(UUID ordemServicoId);

    OrdemServicoResponseDTO finalizar(UUID ordemServicoId);

    OrdemServicoResponseDTO entregar(UUID ordemServicoId);
}
