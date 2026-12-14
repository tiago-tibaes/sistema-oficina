package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record VeiculoResponseDTO(UUID id, UUID clienteId, String placa, String marca, String modelo, Integer ano,
                                   LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {}
