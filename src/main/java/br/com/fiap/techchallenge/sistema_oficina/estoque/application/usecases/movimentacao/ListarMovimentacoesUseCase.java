package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;

import java.util.List;
import java.util.UUID;

public interface ListarMovimentacoesUseCase {
    List<MovimentacaoEstoqueResponseDTO> executePorItem(UUID itemId, TipoItem tipoItem);
    List<MovimentacaoEstoqueResponseDTO> executeTodas();
}
