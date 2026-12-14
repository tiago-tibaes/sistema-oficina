package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared;

import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;

public class PecaException extends DomainException {
    public PecaException(String message) {
        super(message);
    }
}
