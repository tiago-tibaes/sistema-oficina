package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.BuscarClientePorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.OrdemServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.ports.NotificacaoService;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.AtualizarStatusOrdemServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.OrdemServicoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AtualizarStatusOrdemServicoUseCaseImpl implements AtualizarStatusOrdemServicoUseCase {

    private static final Logger log = LoggerFactory.getLogger(AtualizarStatusOrdemServicoUseCaseImpl.class);

    private final OrdemServicoRepository repository;
    private final OrdemServicoConverter converter;
    private final BuscarClientePorIdUseCase buscarCliente;
    private final NotificacaoService notificacaoService;

    public AtualizarStatusOrdemServicoUseCaseImpl(OrdemServicoRepository repository,
                                                   OrdemServicoConverter converter,
                                                   BuscarClientePorIdUseCase buscarCliente,
                                                   NotificacaoService notificacaoService) {
        this.repository = repository;
        this.converter = converter;
        this.buscarCliente = buscarCliente;
        this.notificacaoService = notificacaoService;
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO iniciarDiagnostico(UUID ordemServicoId) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);
        os.iniciarDiagnostico();
        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO aguardarAprovacao(UUID ordemServicoId) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);
        os.aguardarAprovacao();
        OrdemServico saved = repository.salvar(os);
        enviarEmailAprovacao(saved);
        return converter.toResponse(saved);
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO iniciarExecucao(UUID ordemServicoId) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);
        os.iniciarExecucao();
        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO finalizar(UUID ordemServicoId) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);
        os.finalizar();
        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }

    @Override
    @Transactional
    public OrdemServicoResponseDTO entregar(UUID ordemServicoId) {
        OrdemServico os = buscarOrdemServico(ordemServicoId);
        os.entregar();
        OrdemServico saved = repository.salvar(os);
        return converter.toResponse(saved);
    }

    private void enviarEmailAprovacao(OrdemServico os) {
        try {
            Cliente cliente = buscarCliente.execute(os.getClienteId());
            notificacaoService.notificarAguardandoAprovacao(
                    os.getId(),
                    cliente.getNome(),
                    cliente.getEmail().getValor(),
                    cliente.getId(),
                    os.getValorTotal()
            );
        } catch (Exception e) {
            log.warn("Não foi possível enviar email de aprovação para OS {}: {}", os.getId(), e.getMessage());
        }
    }

    private OrdemServico buscarOrdemServico(UUID ordemServicoId) {
        return repository.buscarPorId(ordemServicoId)
                .orElseThrow(() -> new OrdemServicoNotFoundException(
                        "Ordem de Serviço não encontrada: " + ordemServicoId));
    }
}
