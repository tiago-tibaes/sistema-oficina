package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record OrcamentoRequestDTO(
        @NotNull(message = "ID da Ordem de Serviço é obrigatório")
        UUID ordemServicoId,

        @NotNull(message = "ID do Cliente é obrigatório")
        UUID clienteId
) {}
