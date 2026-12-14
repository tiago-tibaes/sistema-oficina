package br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos;

import java.math.BigDecimal;

public record ServicoRequestDTO(
        String nome,
        String descricao,
        BigDecimal preco,
        Integer tempoEstimado,
        String categoria
) {}
