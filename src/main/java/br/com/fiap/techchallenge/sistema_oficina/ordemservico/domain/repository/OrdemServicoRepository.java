package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.ItemOrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;

public interface OrdemServicoRepository {
    OrdemServico salvar(OrdemServico ordemServico);
    Optional<OrdemServico> buscarPorId(UUID id);
    List<OrdemServico> listarTodas();
    List<OrdemServico> buscarPorClienteId(UUID clienteId);
    List<OrdemServico> buscarPorVeiculoId(UUID veiculoId);
    List<OrdemServico> buscarPorStatus(String status);
    void deletar(UUID id);

    ItemOrdemServico salvarItem(ItemOrdemServico item);
    List<ItemOrdemServico> buscarItensPorOrdemServicoId(UUID ordemServicoId);
    void deletarItem(UUID itemId);

    List<OrdemServico> buscarOrdensComTempoExecucao();
}

