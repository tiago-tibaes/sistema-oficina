package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.repository.ClienteRepository;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.entity.VeiculoJpaEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class VeiculoMapper {

    private final ClienteRepository clienteRepository;

    public VeiculoMapper(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public void updateEntity(VeiculoJpaEntity entity, Veiculo veiculo) {
        if (veiculo == null || entity == null) {
            return;
        }

        ClienteJpaEntity cliente = buscarCliente(veiculo.getClienteId());
        entity.setCliente(cliente);
        entity.setPlaca(veiculo.getPlaca().getValor());
        entity.setMarca(veiculo.getMarca().getValor());
        entity.setModelo(veiculo.getModelo().getValor());
        entity.setAno(veiculo.getAno().getValor());
        entity.setDtCriacao(veiculo.getDtCriacao());
        entity.setDtAtualizacao(veiculo.getDtAtualizacao());
        entity.setDtExclusao(veiculo.getDtExclusao());
    }

    public VeiculoJpaEntity toNewEntity(Veiculo veiculo) {
        if (veiculo == null) {
            return null;
        }

        ClienteJpaEntity cliente = buscarCliente(veiculo.getClienteId());

        VeiculoJpaEntity entity = new VeiculoJpaEntity();
        entity.setCliente(cliente);
        entity.setPlaca(veiculo.getPlaca().getValor());
        entity.setMarca(veiculo.getMarca().getValor());
        entity.setModelo(veiculo.getModelo().getValor());
        entity.setAno(veiculo.getAno().getValor());
        entity.setDtCriacao(veiculo.getDtCriacao());
        entity.setDtAtualizacao(veiculo.getDtAtualizacao());
        entity.setDtExclusao(veiculo.getDtExclusao());

        return entity;
    }

    public Veiculo toDomain(VeiculoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Veiculo.reconstituir(
                entity.getId(),
                entity.getClienteId(),
                entity.getPlaca(),
                entity.getMarca(),
                entity.getModelo(),
                entity.getAno(),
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
}
