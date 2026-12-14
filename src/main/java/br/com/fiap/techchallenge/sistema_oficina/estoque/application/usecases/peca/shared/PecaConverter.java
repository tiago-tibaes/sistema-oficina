package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.shared;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import org.springframework.stereotype.Component;

@Component
public class PecaConverter {

    public PecaResponseDTO pecaToPecaResponseDTO(Peca peca){
        return new PecaResponseDTO( peca.getId(),
                                    peca.getNome().getValor(),
                                    peca.getMarca().getValor(),
                                    peca.getModelo().getValor(),
                                    peca.getAno().getValor(),
                                    peca.getCategoria().getValor(),
                                    peca.getDescricao().getValor(),
                                    peca.getCodigo().getValor(),
                                    peca.getQuantidade().getValor(),
                                    peca.getGarantiaPorKM().getValor(),
                                    peca.getGarantiaPorTempo().getValor(),
                                    peca.getDtCriacao(),
                                    peca.getDtAtualizacao(),
                                    peca.getDtExclusao()
        );
    }
}
