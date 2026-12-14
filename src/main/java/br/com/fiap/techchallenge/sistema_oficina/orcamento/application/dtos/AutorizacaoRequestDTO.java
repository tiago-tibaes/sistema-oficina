package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AutorizacaoRequestDTO(
        @NotNull(message = "ID do Cliente é obrigatório")
        UUID clienteId,

        String observacao
) {}
