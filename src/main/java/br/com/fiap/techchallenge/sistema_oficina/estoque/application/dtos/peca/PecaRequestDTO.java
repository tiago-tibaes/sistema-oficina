package br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca;

public record PecaRequestDTO(String nome,
                             String marca,
                             String modelo,
                             Integer ano,
                             String categoria,
                             String descricao,
                             String codigo,
                             Integer quantidade,
                             Integer garantiaPorKm,
                             Integer garantiaPorTempo
) {}
