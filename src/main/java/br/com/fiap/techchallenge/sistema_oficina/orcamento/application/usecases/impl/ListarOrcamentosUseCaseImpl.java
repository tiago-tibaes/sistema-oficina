package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.ListarOrcamentosUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ListarOrcamentosUseCaseImpl implements ListarOrcamentosUseCase {

    private final OrcamentoRepository orcamentoRepository;

    public ListarOrcamentosUseCaseImpl(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    @Override
    public List<Orcamento> listarTodos() {
        return orcamentoRepository.listarTodos();
    }

    @Override
    public Optional<Orcamento> buscarPorId(UUID id) {
        return orcamentoRepository.buscarPorId(id);
    }

    @Override
    public Optional<Orcamento> buscarPorOrdemServicoId(UUID ordemServicoId) {
        return orcamentoRepository.buscarPorOrdemServicoId(ordemServicoId);
    }

    @Override
    public List<Orcamento> buscarPorClienteId(UUID clienteId) {
        return orcamentoRepository.buscarPorClienteId(clienteId);
    }

    @Override
    public List<Orcamento> buscarAguardandoAprovacao() {
        return orcamentoRepository.buscarAguardandoAprovacao();
    }
}
