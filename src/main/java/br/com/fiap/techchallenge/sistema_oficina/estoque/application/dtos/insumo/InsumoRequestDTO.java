package br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo;

public record InsumoRequestDTO(String nome,
                               String marca,
                               Integer ano,
                               String descricao,
                               String tipoBase,
                               String viscosidade,
                               String codigo,
                               String especificacao,
                               Integer garantiaPorTempo,
                               Integer quantidade
) {}
