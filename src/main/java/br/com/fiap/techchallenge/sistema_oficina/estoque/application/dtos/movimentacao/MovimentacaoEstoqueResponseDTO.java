package br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoMovimentacao;

import java.time.LocalDateTime;
import java.util.UUID;

public record MovimentacaoEstoqueResponseDTO(
        UUID id,
        UUID itemId,
        TipoItem tipoItem,
        TipoMovimentacao tipoMovimentacao,
        Integer quantidade,
        Integer quantidadeAnterior,
        Integer quantidadeAtual,
        String observacao,
        LocalDateTime dtMovimentacao
) {}
