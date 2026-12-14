package br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ServicoResponseDTO(
        UUID id,
        String nome,
        String descricao,
        BigDecimal preco,
        Integer tempoEstimado,
        String categoria,
        LocalDateTime dtCriacao,
        LocalDateTime dtAtualizacao,
        LocalDateTime dtExclusao
) {}
