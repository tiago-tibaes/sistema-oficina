package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record EnviarOrcamentoRequestDTO(
        @Min(value = 1, message = "Dias de validade deve ser pelo menos 1")
        @Max(value = 90, message = "Dias de validade deve ser no máximo 90")
        Integer diasValidade
) {
    public EnviarOrcamentoRequestDTO {
        if (diasValidade == null) {
            diasValidade = 7;
        }
    }
}
