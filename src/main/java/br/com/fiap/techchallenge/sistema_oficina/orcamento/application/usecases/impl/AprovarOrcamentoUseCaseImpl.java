package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.AprovarOrcamentoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service("aprovarOrcamentoUseCaseOrcamento")
public class AprovarOrcamentoUseCaseImpl implements AprovarOrcamentoUseCase {

    private final OrcamentoRepository orcamentoRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public AprovarOrcamentoUseCaseImpl(OrcamentoRepository orcamentoRepository,
                                        OrdemServicoRepository ordemServicoRepository) {
        this.orcamentoRepository = orcamentoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Override
    @Transactional
    public Orcamento execute(UUID orcamentoId, UUID clienteId, String observacao) {
        Orcamento orcamento = orcamentoRepository.buscarPorId(orcamentoId)
                .orElseThrow(() -> new OrcamentoNotFoundException(orcamentoId));

        Autorizacao autorizacao = orcamento.aprovar(clienteId, observacao);
        orcamentoRepository.salvarAutorizacao(autorizacao);
        Orcamento salvo = orcamentoRepository.salvar(orcamento);

        iniciarExecucaoOS(orcamento.getOrdemServicoId());

        return salvo;
    }

    private void iniciarExecucaoOS(UUID ordemServicoId) {
        ordemServicoRepository.buscarPorId(ordemServicoId)
                .ifPresent(os -> {
                    os.iniciarExecucao();
                    ordemServicoRepository.salvar(os);
                });
    }
}
