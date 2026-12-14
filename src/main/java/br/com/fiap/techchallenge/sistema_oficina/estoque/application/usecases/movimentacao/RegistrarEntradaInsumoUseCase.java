package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;

public interface RegistrarEntradaInsumoUseCase {
    MovimentacaoEstoqueResponseDTO execute(MovimentacaoEstoqueRequestDTO request);
}
