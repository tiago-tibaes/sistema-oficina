package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record AutorizacaoResponseDTO(
        UUID id,
        UUID orcamentoId,
        UUID clienteId,
        String tipo,
        String tipoDescricao,
        String observacao,
        LocalDateTime dataAutorizacao
) {}
