package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemOrdemServicoResponseDTO(
    UUID id,
    UUID ordemServicoId,
    String tipoItem,
    String tipoItemDescricao,
    UUID itemId,
    String descricao,
    Integer quantidade,
    BigDecimal valorUnitario,
    BigDecimal valorTotal
) {}
