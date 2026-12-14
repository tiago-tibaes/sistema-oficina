package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.CancelarOrcamentoUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CancelarOrcamentoUseCaseImpl implements CancelarOrcamentoUseCase {

    private final OrcamentoRepository orcamentoRepository;

    public CancelarOrcamentoUseCaseImpl(OrcamentoRepository orcamentoRepository) {
        this.orcamentoRepository = orcamentoRepository;
    }

    @Override
    @Transactional
    public Orcamento execute(UUID orcamentoId) {
        Orcamento orcamento = orcamentoRepository.buscarPorId(orcamentoId)
                .orElseThrow(() -> new OrcamentoNotFoundException(orcamentoId));

        orcamento.cancelar();
        return orcamentoRepository.salvar(orcamento);
    }
}
