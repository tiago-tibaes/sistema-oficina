package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrcamentoResponseDTO(
        UUID id,
        UUID ordemServicoId,
        UUID clienteId,
        String status,
        BigDecimal valorTotal,
        LocalDateTime validoAte,
        LocalDateTime dtCriacao,
        LocalDateTime dtAtualizacao,
        LocalDateTime dtEnvio,
        LocalDateTime dtResposta,
        List<ItemOrcamentoResponseDTO> itens,
        List<AutorizacaoResponseDTO> autorizacoes
) {}
