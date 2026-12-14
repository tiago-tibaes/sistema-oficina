package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;

import java.util.UUID;

public interface EnviarOrcamentoUseCase {
    Orcamento execute(UUID orcamentoId, Integer diasValidade);
}
