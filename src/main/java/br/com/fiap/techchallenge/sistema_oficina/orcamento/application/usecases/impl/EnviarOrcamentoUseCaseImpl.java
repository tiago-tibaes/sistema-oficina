package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.EnviarOrcamentoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.StatusOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class EnviarOrcamentoUseCaseImpl implements EnviarOrcamentoUseCase {

    private final OrcamentoRepository orcamentoRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public EnviarOrcamentoUseCaseImpl(OrcamentoRepository orcamentoRepository,
                                       OrdemServicoRepository ordemServicoRepository) {
        this.orcamentoRepository = orcamentoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Override
    @Transactional
    public Orcamento execute(UUID orcamentoId, Integer diasValidade) {
        Orcamento orcamento = orcamentoRepository.buscarPorId(orcamentoId)
                .orElseThrow(() -> new OrcamentoNotFoundException(orcamentoId));

        if (diasValidade != null) {
            orcamento.enviarParaAprovacao(diasValidade);
        } else {
            orcamento.enviarParaAprovacao();
        }

        Orcamento salvo = orcamentoRepository.salvar(orcamento);

        transicionarOSParaAguardandoAprovacao(orcamento.getOrdemServicoId());

        return salvo;
    }

    private void transicionarOSParaAguardandoAprovacao(UUID ordemServicoId) {
        ordemServicoRepository.buscarPorId(ordemServicoId)
                .ifPresent(os -> {
                    
                    if (StatusOrdemServico.RECEBIDA.equals(os.getStatus().getValor())) {
                        os.iniciarDiagnostico();
                    }
                    
                    if (StatusOrdemServico.EM_DIAGNOSTICO.equals(os.getStatus().getValor())) {
                        os.aguardarAprovacao();
                    }
                    ordemServicoRepository.salvar(os);
                });
    }
}
