package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared;

import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;

public class ServicoException extends DomainException {
    public ServicoException(String message) {
        super(message);
    }
}
