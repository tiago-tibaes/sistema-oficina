package br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.shared;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;
import org.springframework.stereotype.Component;

@Component
public class ServicoConverter {

    public ServicoResponseDTO toResponseDTO(Servico servico) {
        return new ServicoResponseDTO(
                servico.getId(),
                servico.getNome().getValor(),
                servico.getDescricao().getValor(),
                servico.getPreco().getValor(),
                servico.getTempoEstimado().getValor(),
                servico.getCategoria().getValor(),
                servico.getDtCriacao(),
                servico.getDtAtualizacao(),
                servico.getDtExclusao()
        );
    }
}
