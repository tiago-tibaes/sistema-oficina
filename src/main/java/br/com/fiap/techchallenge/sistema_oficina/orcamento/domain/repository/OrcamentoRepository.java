package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrcamentoRepository {

    Orcamento salvar(Orcamento orcamento);

    Optional<Orcamento> buscarPorId(UUID id);

    Optional<Orcamento> buscarPorOrdemServicoId(UUID ordemServicoId);

    List<Orcamento> buscarPorClienteId(UUID clienteId);

    List<Orcamento> listarTodos();

    List<Orcamento> buscarAguardandoAprovacao();

    void deletar(UUID id);

    ItemOrcamento salvarItem(ItemOrcamento item);

    List<ItemOrcamento> buscarItensPorOrcamentoId(UUID orcamentoId);

    void deletarItem(UUID itemId);

    Autorizacao salvarAutorizacao(Autorizacao autorizacao);

    List<Autorizacao> buscarAutorizacoesPorOrcamentoId(UUID orcamentoId);
}

