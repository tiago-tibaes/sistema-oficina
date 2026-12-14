package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos;

import java.util.List;
import java.util.UUID;

public record CriarOrdemServicoRequestDTO(
    UUID clienteId,
    UUID veiculoId,
    String descricao,
    List<ItemOrdemServicoRequestDTO> itens
) {}
