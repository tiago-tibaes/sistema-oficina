package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.OrcamentoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.OrdemServicoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class OrcamentoMapper {

    private final OrdemServicoRepository ordemServicoRepository;
    private final ClienteRepository clienteRepository;

    public OrcamentoMapper(OrdemServicoRepository ordemServicoRepository,
                           ClienteRepository clienteRepository) {
        this.ordemServicoRepository = ordemServicoRepository;
        this.clienteRepository = clienteRepository;
    }

    public void updateEntity(OrcamentoJpaEntity entity, Orcamento orcamento) {
        if (orcamento == null || entity == null) {
            return;
        }

        OrdemServicoJpaEntity ordemServico = buscarOrdemServico(orcamento.getOrdemServicoId());
        ClienteJpaEntity cliente = buscarCliente(orcamento.getClienteId());

        entity.setOrdemServico(ordemServico);
        entity.setCliente(cliente);
        entity.setStatus(orcamento.getStatus().name());
        entity.setValorTotal(orcamento.getValorTotal());
        entity.setValidoAte(orcamento.getValidoAte());
        entity.setDtCriacao(orcamento.getDtCriacao());
        entity.setDtAtualizacao(orcamento.getDtAtualizacao());
        entity.setDtEnvio(orcamento.getDtEnvio());
        entity.setDtResposta(orcamento.getDtResposta());
    }

    public OrcamentoJpaEntity toNewEntity(Orcamento orcamento) {
        if (orcamento == null) {
            return null;
        }

        OrdemServicoJpaEntity ordemServico = buscarOrdemServico(orcamento.getOrdemServicoId());
        ClienteJpaEntity cliente = buscarCliente(orcamento.getClienteId());

        OrcamentoJpaEntity entity = new OrcamentoJpaEntity();
        entity.setOrdemServico(ordemServico);
        entity.setCliente(cliente);
        entity.setStatus(orcamento.getStatus().name());
        entity.setValorTotal(orcamento.getValorTotal());
        entity.setValidoAte(orcamento.getValidoAte());
        entity.setDtCriacao(orcamento.getDtCriacao());
        entity.setDtAtualizacao(orcamento.getDtAtualizacao());
        entity.setDtEnvio(orcamento.getDtEnvio());
        entity.setDtResposta(orcamento.getDtResposta());
        return entity;
    }

    public Orcamento toDomain(OrcamentoJpaEntity entity) {
        return toDomain(entity, List.of(), List.of());
    }

    public Orcamento toDomain(OrcamentoJpaEntity entity, List<ItemOrcamento> itens, List<Autorizacao> autorizacoes) {
        if (entity == null) {
            return null;
        }

        return Orcamento.reconstituir(
                entity.getId(),
                entity.getOrdemServicoId(),
                entity.getClienteId(),
                StatusOrcamento.valueOf(entity.getStatus()),
                entity.getValorTotal(),
                entity.getValidoAte(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtEnvio(),
                entity.getDtResposta(),
                itens,
                autorizacoes
        );
    }

    private OrdemServicoJpaEntity buscarOrdemServico(UUID ordemServicoId) {
        ordemServicoRepository.buscarPorId(ordemServicoId)
                .orElseThrow(() -> new DomainException("Ordem de Serviço não encontrada com ID: " + ordemServicoId));

        OrdemServicoJpaEntity ordemServico = new OrdemServicoJpaEntity();
        ordemServico.setId(ordemServicoId);
        return ordemServico;
    }

    private ClienteJpaEntity buscarCliente(UUID clienteId) {
        clienteRepository.buscarPorId(clienteId)
                .orElseThrow(() -> new DomainException("Cliente não encontrado com ID: " + clienteId));

        ClienteJpaEntity cliente = new ClienteJpaEntity();
        cliente.setId(clienteId);
        return cliente;
    }
}

