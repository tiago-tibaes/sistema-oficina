package br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao;

import java.util.UUID;

public record MovimentacaoEstoqueRequestDTO(
        UUID itemId,
        Integer quantidade,
        String observacao
) {}
