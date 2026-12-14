package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrdemServicoResponseDTO(
    UUID id,
    UUID clienteId,
    UUID veiculoId,
    String descricao,
    BigDecimal valorTotal,
    String status,
    String statusDescricao,
    List<ItemOrdemServicoResponseDTO> itens,
    LocalDateTime dtCriacao,
    LocalDateTime dtAtualizacao,
    LocalDateTime dtExclusao,
    LocalDateTime dtInicioExecucao,
    LocalDateTime dtFimExecucao,
    Long tempoExecucaoMinutos
) {
    
    public OrdemServicoResponseDTO(
            UUID id,
            UUID clienteId,
            UUID veiculoId,
            String descricao,
            BigDecimal valorTotal,
            String status,
            String statusDescricao,
            LocalDateTime dtCriacao,
            LocalDateTime dtAtualizacao,
            LocalDateTime dtExclusao
    ) {
        this(id, clienteId, veiculoId, descricao, valorTotal, status, statusDescricao,
             List.of(), dtCriacao, dtAtualizacao, dtExclusao, null, null, null);
    }
}
