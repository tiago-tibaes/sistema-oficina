package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public void updateEntity(ClienteJpaEntity entity, Cliente cliente) {
        if (cliente == null || entity == null) {
            return;
        }

        entity.setNome(cliente.getNome());
        entity.setEmail(cliente.getEmail().getValor());
        entity.setTelefone(cliente.getTelefone() != null ? cliente.getTelefone().getValor() : null);
        entity.setCpf(cliente.getCpf() != null ? cliente.getCpf().getValor() : null);
        entity.setCnpj(cliente.getCnpj() != null ? cliente.getCnpj().getValor() : null);
        entity.setDtCriacao(cliente.getDtCriacao());
        entity.setDtAtualizacao(cliente.getDtAtualizacao());
        entity.setDtExclusao(cliente.getDtExclusao());
    }

    public ClienteJpaEntity toNewEntity(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        ClienteJpaEntity entity = new ClienteJpaEntity();
        entity.setNome(cliente.getNome());
        entity.setEmail(cliente.getEmail().getValor());
        entity.setTelefone(cliente.getTelefone() != null ? cliente.getTelefone().getValor() : null);
        entity.setCpf(cliente.getCpf() != null ? cliente.getCpf().getValor() : null);
        entity.setCnpj(cliente.getCnpj() != null ? cliente.getCnpj().getValor() : null);
        entity.setDtCriacao(cliente.getDtCriacao());
        entity.setDtAtualizacao(cliente.getDtAtualizacao());
        entity.setDtExclusao(cliente.getDtExclusao());

        return entity;
    }

    public Cliente toDomain(ClienteJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Cliente.reconstituir(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getTelefone(),
                entity.getCpf(),
                entity.getCnpj(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtExclusao()
        );
    }
}
