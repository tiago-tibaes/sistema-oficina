package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.shared;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import org.springframework.stereotype.Component;

@Component
public class InsumoConverter {

    public InsumoResponseDTO insumoToInsumoResponseDTO(Insumo insumo){
        return new InsumoResponseDTO( insumo.getId(),
                                      insumo.getNome().getValor(),
                                      insumo.getMarca().getValor(),
                                      insumo.getAno().getValor(),
                                      insumo.getDescricao().getValor(),
                                      insumo.getTipoBase().getValor(),
                                      insumo.getViscosidade().getValor(),
                                      insumo.getCodigo().getValor(),
                                      insumo.getEspecificacao().getValor(),
                                      insumo.getGarantiaPorTempo().getValor(),
                                      insumo.getQuantidade().getValor(),
                                      insumo.getDtCriacao(),
                                      insumo.getDtAtualizacao(),
                                      insumo.getDtExclusao()
        );
    }
}
