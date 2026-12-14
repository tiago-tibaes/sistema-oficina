package br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo;

import java.time.LocalDateTime;
import java.util.UUID;

public record InsumoResponseDTO(UUID id,
                                String nome,
                                String marca,
                                Integer ano,
                                String descricao,
                                String tipoBase,
                                String viscosidade,
                                String codigo,
                                String especificações,
                                Integer garantiaPorTempo,
                                Integer quantidade,
                                LocalDateTime dtCriacao,
                                LocalDateTime dtAtualizacao,
                                LocalDateTime dtExclusao) {}
