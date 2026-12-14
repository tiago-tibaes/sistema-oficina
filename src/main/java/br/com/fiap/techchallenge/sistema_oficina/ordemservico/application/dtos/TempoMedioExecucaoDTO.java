package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos;

public record TempoMedioExecucaoDTO(
    Long tempoMedioMinutos,
    Long tempoMedioHoras,
    String tempoMedioFormatado,
    Integer totalOrdensAnalisadas
) {}
