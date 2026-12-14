package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;

import java.util.UUID;

public interface AprovarOrcamentoUseCase {
    Orcamento execute(UUID orcamentoId, UUID clienteId, String observacao);
}
