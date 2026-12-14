package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;

import java.util.List;

public interface ListarServicosUseCase {
    List<ServicoResponseDTO> execute();
}
