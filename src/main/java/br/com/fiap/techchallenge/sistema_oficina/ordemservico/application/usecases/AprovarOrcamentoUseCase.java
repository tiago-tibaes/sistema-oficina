package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;

import java.util.UUID;

public interface AprovarOrcamentoUseCase {

    OrdemServicoResponseDTO aprovar(UUID ordemServicoId, UUID clienteId);

    OrdemServicoResponseDTO rejeitar(UUID ordemServicoId, UUID clienteId, String motivo);
}
