package br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca;

import java.time.LocalDateTime;
import java.util.UUID;

public record PecaResponseDTO(  UUID id,
                                String nome,
                                String marca,
                                String modelo,
                                Integer ano,
                                String categoria,
                                String descricao,
                                String codigo,
                                Integer quantidade,
                                Integer garantiaPorKm,
                                Integer garantiaPorTempo,
                                LocalDateTime dtCriacao,
                                LocalDateTime dtAtualizacao,
                                LocalDateTime dtExclusao) {}
