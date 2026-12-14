package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.AprovarOrcamentoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.OrdemServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AprovarOrcamentoUseCaseImpl implements AprovarOrcamentoUseCase {

    private final OrdemServicoRepository repository;
    private final OrdemServicoConverter converter;

    public AprovarOrcamentoUseCaseImpl(OrdemServicoRepository repository,
                                        OrdemServicoConverter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO aprovar(UUID ordemServicoId, UUID clienteId) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);

        validarCliente(os, clienteId);

        if (!os.isAguardandoAprovacao()) {
            throw new DomainException("A Ordem de Serviço não está aguardando aprovação");
        }

        os.iniciarExecucao();

        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO rejeitar(UUID ordemServicoId, UUID clienteId, String motivo) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);

        validarCliente(os, clienteId);

        if (!os.isAguardandoAprovacao()) {
            throw new DomainException("A Ordem de Serviço não está aguardando aprovação");
        }

        String novaDescricao = os.getDescricao() + " [ORÇAMENTO REJEITADO: " + motivo + "]";
        os.atualizarDescricao(novaDescricao);

        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }

    private OrdemServico buscarOrdemServico(UUID ordemServicoId) {
        return repository.buscarPorId(ordemServicoId)
                .orElseThrow(() -> new OrdemServicoNotFoundException(
                        "Ordem de Serviço não encontrada: " + ordemServicoId));
    }

    private void validarCliente(OrdemServico os, UUID clienteId) {
        if (!os.getClienteId().equals(clienteId)) {
            throw new DomainException("Cliente não autorizado para esta Ordem de Serviço");
        }
    }
}
