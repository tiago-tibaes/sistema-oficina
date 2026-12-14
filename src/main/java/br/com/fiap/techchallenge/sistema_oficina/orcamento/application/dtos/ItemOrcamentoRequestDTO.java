package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemOrcamentoRequestDTO(
        @NotBlank(message = "Tipo do item é obrigatório (SERVICO, PECA, INSUMO)")
        String tipoItem,

        @NotNull(message = "ID do item é obrigatório")
        UUID itemId,

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        @NotNull(message = "Quantidade é obrigatória")
        @Positive(message = "Quantidade deve ser maior que zero")
        Integer quantidade,

        @NotNull(message = "Valor unitário é obrigatório")
        @Positive(message = "Valor unitário deve ser maior que zero")
        BigDecimal valorUnitario
) {}
