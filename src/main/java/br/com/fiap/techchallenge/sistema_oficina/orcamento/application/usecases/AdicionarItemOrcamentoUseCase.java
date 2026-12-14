package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;

import java.math.BigDecimal;
import java.util.UUID;

public interface AdicionarItemOrcamentoUseCase {
    Orcamento execute(UUID orcamentoId, String tipoItem, UUID itemId, String descricao,
                      Integer quantidade, BigDecimal valorUnitario);
}
