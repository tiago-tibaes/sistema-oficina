package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.shared;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao.MovimentacaoEstoque;
import org.springframework.stereotype.Component;

@Component
public class MovimentacaoConverter {

    public MovimentacaoEstoqueResponseDTO toResponseDTO(MovimentacaoEstoque movimentacao) {
        return new MovimentacaoEstoqueResponseDTO(
                movimentacao.getId(),
                movimentacao.getItemId(),
                movimentacao.getTipoItem(),
                movimentacao.getTipoMovimentacao(),
                movimentacao.getQuantidade(),
                movimentacao.getQuantidadeAnterior(),
                movimentacao.getQuantidadeAtual(),
                movimentacao.getObservacao(),
                movimentacao.getDtMovimentacao()
        );
    }
}
