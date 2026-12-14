package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemOrdemServicoRequestDTO(
    String tipoItem,      
    UUID itemId,          
    String descricao,     
    Integer quantidade,   
    BigDecimal valorUnitario  
) {}
