package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ListarOrcamentosUseCase {
    List<Orcamento> listarTodos();

    Optional<Orcamento> buscarPorId(UUID id);

    Optional<Orcamento> buscarPorOrdemServicoId(UUID ordemServicoId);

    List<Orcamento> buscarPorClienteId(UUID clienteId);

    List<Orcamento> buscarAguardandoAprovacao();
}
