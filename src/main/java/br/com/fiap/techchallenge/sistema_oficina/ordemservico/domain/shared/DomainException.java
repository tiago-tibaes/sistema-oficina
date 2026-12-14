package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared;

public class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}
