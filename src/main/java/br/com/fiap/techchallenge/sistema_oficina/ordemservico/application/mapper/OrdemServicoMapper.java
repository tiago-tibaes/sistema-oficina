package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.entity.VeiculoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.OrdemServicoJpaEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class OrdemServicoMapper {

    private final ClienteRepository clienteRepository;
    private final VeiculoRepository veiculoRepository;

    public OrdemServicoMapper(ClienteRepository clienteRepository,
                               VeiculoRepository veiculoRepository) {
        this.clienteRepository = clienteRepository;
        this.veiculoRepository = veiculoRepository;
    }

    public void updateEntity(OrdemServicoJpaEntity entity, OrdemServico ordemServico) {
        if (ordemServico == null || entity == null) {
            return;
        }

        ClienteJpaEntity cliente = buscarCliente(ordemServico.getClienteId());
        VeiculoJpaEntity veiculo = buscarVeiculo(ordemServico.getVeiculoId());

        entity.setCliente(cliente);
        entity.setVeiculo(veiculo);
        entity.setDescricao(ordemServico.getDescricao());
        entity.setValorTotal(ordemServico.getValorTotal());
        entity.setStatus(ordemServico.getStatus().getValor());
        entity.setDtCriacao(ordemServico.getDtCriacao());
        entity.setDtAtualizacao(ordemServico.getDtAtualizacao());
        entity.setDtExclusao(ordemServico.getDtExclusao());
        entity.setDtInicioExecucao(ordemServico.getDtInicioExecucao());
        entity.setDtFimExecucao(ordemServico.getDtFimExecucao());
    }

    public OrdemServicoJpaEntity toNewEntity(OrdemServico ordemServico) {
        if (ordemServico == null) {
            return null;
        }

        ClienteJpaEntity cliente = buscarCliente(ordemServico.getClienteId());
        VeiculoJpaEntity veiculo = buscarVeiculo(ordemServico.getVeiculoId());

        OrdemServicoJpaEntity entity = new OrdemServicoJpaEntity();
        entity.setCliente(cliente);
        entity.setVeiculo(veiculo);
        entity.setDescricao(ordemServico.getDescricao());
        entity.setValorTotal(ordemServico.getValorTotal());
        entity.setStatus(ordemServico.getStatus().getValor());
        entity.setDtCriacao(ordemServico.getDtCriacao());
        entity.setDtAtualizacao(ordemServico.getDtAtualizacao());
        entity.setDtExclusao(ordemServico.getDtExclusao());
        entity.setDtInicioExecucao(ordemServico.getDtInicioExecucao());
        entity.setDtFimExecucao(ordemServico.getDtFimExecucao());
        return entity;
    }

    public OrdemServico toDomain(OrdemServicoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return OrdemServico.reconstituir(
                entity.getId(),
                entity.getClienteId(),
                entity.getVeiculoId(),
                entity.getDescricao(),
                entity.getValorTotal(),
                entity.getStatus(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtExclusao()
        );
    }

    private ClienteJpaEntity buscarCliente(UUID clienteId) {
        clienteRepository.buscarPorId(clienteId)
                .orElseThrow(() -> new DomainException("Cliente não encontrado com ID: " + clienteId));

        ClienteJpaEntity cliente = new ClienteJpaEntity();
        cliente.setId(clienteId);
        return cliente;
    }

    private VeiculoJpaEntity buscarVeiculo(UUID veiculoId) {
        veiculoRepository.buscarPorId(veiculoId)
                .orElseThrow(() -> new DomainException("Veículo não encontrado com ID: " + veiculoId));

        VeiculoJpaEntity veiculo = new VeiculoJpaEntity();
        veiculo.setId(veiculoId);
        return veiculo;
    }
}

