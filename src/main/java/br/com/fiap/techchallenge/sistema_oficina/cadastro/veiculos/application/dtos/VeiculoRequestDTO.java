package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos;

import java.util.UUID;

public record VeiculoRequestDTO(UUID clienteId, String placa, String marca, String modelo, Integer ano) {}
