package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared;

import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;

public class InsumoException extends DomainException {
    public InsumoException(String message) {
        super(message);
    }
}
