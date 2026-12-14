package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao.MovimentacaoEstoque;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MovimentacaoEstoqueRepository {
    MovimentacaoEstoque salvar(MovimentacaoEstoque movimentacao);
    Optional<MovimentacaoEstoque> buscarPorId(UUID id);
    List<MovimentacaoEstoque> listarPorItem(UUID itemId, TipoItem tipoItem);
    List<MovimentacaoEstoque> listarTodas();
}

