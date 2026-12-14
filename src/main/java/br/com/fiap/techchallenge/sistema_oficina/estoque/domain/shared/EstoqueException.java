package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared;

import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;

public class EstoqueException extends DomainException {
    public EstoqueException(String message) {
        super(message);
    }
}
