package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared;

import java.util.UUID;

public class OrcamentoNotFoundException extends OrcamentoException {
    public OrcamentoNotFoundException(String message) {
        super(message);
    }

    public OrcamentoNotFoundException(UUID id) {
        super("Orçamento não encontrado: " + id);
    }
}
