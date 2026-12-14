package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects;

import java.util.Objects;
import java.util.regex.Pattern;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;

public final class Email {
    private final String valor;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", Pattern.CASE_INSENSITIVE);

    private Email(String valor) {
        this.valor = valor;
    }

    public static Email criar(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new DomainException("Email inválido");
        }
        return new Email(email);
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Email email = (Email) o;
        return Objects.equals(valor, email.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}
