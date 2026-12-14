package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects;

import java.util.Objects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;

public final class Marca {
    private final String valor;

    private Marca(String valor) {
        this.valor = Objects.requireNonNull(valor, "Marca não pode ser nula");
    }

    public static Marca criar(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new DomainException("Marca não pode ser vazia");
        }
        return new Marca(marca.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Marca marca = (Marca) o;
        return Objects.equals(valor, marca.valor);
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
