package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases;

import java.util.List;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;

public interface ListarOrdensServicoUseCase {
    List<OrdemServico> execute();
}
