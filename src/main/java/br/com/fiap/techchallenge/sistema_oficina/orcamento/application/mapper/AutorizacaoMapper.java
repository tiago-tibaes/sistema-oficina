package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.AutorizacaoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.OrcamentoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.repository.OrcamentoJpaRepository;
import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AutorizacaoMapper {

    private final OrcamentoJpaRepository orcamentoJpaRepository;
    private final ClienteRepository clienteRepository;

    public AutorizacaoMapper(OrcamentoJpaRepository orcamentoJpaRepository,
                              ClienteRepository clienteRepository) {
        this.orcamentoJpaRepository = orcamentoJpaRepository;
        this.clienteRepository = clienteRepository;
    }

    public void updateEntity(AutorizacaoJpaEntity entity, Autorizacao autorizacao) {
        if (autorizacao == null || entity == null) {
            return;
        }

        OrcamentoJpaEntity orcamento = buscarOrcamento(autorizacao.getOrcamentoId());
        ClienteJpaEntity cliente = buscarCliente(autorizacao.getClienteId());

        entity.setOrcamento(orcamento);
        entity.setCliente(cliente);
        entity.setTipo(autorizacao.getTipo().name());
        entity.setObservacao(autorizacao.getObservacao());
        entity.setDtAutorizacao(autorizacao.getDataAutorizacao());
    }

    public AutorizacaoJpaEntity toNewEntity(Autorizacao autorizacao) {
        if (autorizacao == null) {
            return null;
        }

        OrcamentoJpaEntity orcamento = buscarOrcamento(autorizacao.getOrcamentoId());
        ClienteJpaEntity cliente = buscarCliente(autorizacao.getClienteId());

        AutorizacaoJpaEntity entity = new AutorizacaoJpaEntity();
        entity.setOrcamento(orcamento);
        entity.setCliente(cliente);
        entity.setTipo(autorizacao.getTipo().name());
        entity.setObservacao(autorizacao.getObservacao());
        entity.setDtAutorizacao(autorizacao.getDataAutorizacao());
        return entity;
    }

    public Autorizacao toDomain(AutorizacaoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Autorizacao.reconstituir(
                entity.getId(),
                entity.getOrcamentoId(),
                entity.getClienteId(),
                Autorizacao.TipoAutorizacao.valueOf(entity.getTipo()),
                entity.getObservacao(),
                entity.getDtAutorizacao()
        );
    }

    private OrcamentoJpaEntity buscarOrcamento(UUID orcamentoId) {
        return orcamentoJpaRepository.findById(orcamentoId)
                .orElseThrow(() -> new DomainException("Orçamento não encontrado com ID: " + orcamentoId));
    }

    private ClienteJpaEntity buscarCliente(UUID clienteId) {
        clienteRepository.buscarPorId(clienteId)
                .orElseThrow(() -> new DomainException("Cliente não encontrado com ID: " + clienteId));

        ClienteJpaEntity cliente = new ClienteJpaEntity();
        cliente.setId(clienteId);
        return cliente;
    }
}

