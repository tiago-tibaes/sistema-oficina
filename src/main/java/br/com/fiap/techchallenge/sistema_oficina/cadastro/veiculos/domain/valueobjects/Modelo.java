package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects;

import java.util.Objects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;

public final class Modelo {
    private final String valor;

    private Modelo(String valor) {
        this.valor = Objects.requireNonNull(valor, "Modelo não pode ser nulo");
    }

    public static Modelo criar(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new DomainException("Modelo não pode ser vazio");
        }
        return new Modelo(modelo.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Modelo modelo = (Modelo) o;
        return Objects.equals(valor, modelo.valor);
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
