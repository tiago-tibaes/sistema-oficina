package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.usecases.shared;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos.ClienteResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteConverter {

    public ClienteResponseDTO toResponseDTO(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail().getValor(),
                cliente.getTelefone() != null ? cliente.getTelefone().getValor() : null,
                cliente.getCpf() != null ? cliente.getCpf().getValor() : null,
                cliente.getCnpj() != null ? cliente.getCnpj().getValor() : null,
                cliente.getDtCriacao(),
                cliente.getDtAtualizacao(),
                cliente.getDtExclusao()
        );
    }
}
