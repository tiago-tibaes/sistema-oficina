package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemOrcamentoResponseDTO(
        UUID id,
        UUID orcamentoId,
        String tipoItem,
        UUID itemId,
        String descricao,
        Integer quantidade,
        BigDecimal valorUnitario,
        BigDecimal valorTotal
) {}
