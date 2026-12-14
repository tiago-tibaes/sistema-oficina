package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.CriarOrcamentoUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CriarOrcamentoUseCaseImpl implements CriarOrcamentoUseCase {

    private final OrcamentoRepository orcamentoRepository;

    public CriarOrcamentoUseCaseImpl(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    @Override
    @Transactional
    public Orcamento execute(UUID ordemServicoId, UUID clienteId) {
        orcamentoRepository.buscarPorOrdemServicoId(ordemServicoId)
                .ifPresent(existing -> {
                    throw new OrcamentoException("Já existe um orçamento para esta Ordem de Serviço");
                });

        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        return orcamentoRepository.salvar(orcamento);
    }
}
