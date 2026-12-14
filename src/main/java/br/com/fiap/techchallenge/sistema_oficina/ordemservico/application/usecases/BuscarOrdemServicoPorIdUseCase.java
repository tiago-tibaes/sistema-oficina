package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;

public interface BuscarOrdemServicoPorIdUseCase {
    OrdemServico execute(UUID id);
}
