package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.shared;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import org.springframework.stereotype.Component;

@Component
public class VeiculoConverter {

    public VeiculoResponseDTO toResponseDTO(Veiculo veiculo) {
        return new VeiculoResponseDTO(
                veiculo.getId(),
                veiculo.getClienteId(),
                veiculo.getPlaca().getValor(),
                veiculo.getMarca().getValor(),
                veiculo.getModelo().getValor(),
                veiculo.getAno().getValor(),
                veiculo.getDtCriacao(),
                veiculo.getDtAtualizacao(),
                veiculo.getDtExclusao()
        );
    }
}
