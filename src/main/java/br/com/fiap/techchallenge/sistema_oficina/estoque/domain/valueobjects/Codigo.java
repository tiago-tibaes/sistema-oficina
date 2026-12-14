package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;

import java.util.Objects;

public class Codigo {

    private final String valor;

    private Codigo(String codigo) {
        this.valor = Objects.requireNonNull(codigo, "Código não pode ser nulo");
    }

    public static Codigo criar(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new PecaException("Código não pode ser vazio");
        }
        return new Codigo(codigo.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Codigo codigo = (Codigo) o;
        return Objects.equals(valor, codigo.valor);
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
