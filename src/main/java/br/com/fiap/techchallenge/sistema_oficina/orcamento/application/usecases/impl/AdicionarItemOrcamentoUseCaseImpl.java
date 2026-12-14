package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.AdicionarItemOrcamentoUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class AdicionarItemOrcamentoUseCaseImpl implements AdicionarItemOrcamentoUseCase {

    private final OrcamentoRepository orcamentoRepository;

    public AdicionarItemOrcamentoUseCaseImpl(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    @Override
    @Transactional
    public Orcamento execute(UUID orcamentoId, String tipoItem, UUID itemId, String descricao,
                             Integer quantidade, BigDecimal valorUnitario) {
        Orcamento orcamento = orcamentoRepository.buscarPorId(orcamentoId)
                .orElseThrow(() -> new OrcamentoNotFoundException(orcamentoId));

        orcamento.adicionarItem(tipoItem, itemId, descricao, quantidade, valorUnitario);
        return orcamentoRepository.salvar(orcamento);
    }
}
