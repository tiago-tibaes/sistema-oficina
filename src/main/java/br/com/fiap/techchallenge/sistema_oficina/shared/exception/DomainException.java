package br.com.fiap.techchallenge.sistema_oficina.shared.exception;

public class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}
