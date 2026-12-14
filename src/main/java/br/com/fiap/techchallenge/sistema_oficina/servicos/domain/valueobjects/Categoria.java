package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;

import java.util.Objects;

public final class Categoria {

    private final String valor;

    private Categoria(String categoria) {
        this.valor = Objects.requireNonNull(categoria, "Categoria não pode ser nula");
    }

    public static Categoria criar(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new ServicoException("Categoria do serviço não pode ser vazia");
        }
        if (categoria.trim().length() > 50) {
            throw new ServicoException("Categoria do serviço não pode ter mais de 50 caracteres");
        }
        return new Categoria(categoria.trim().toUpperCase());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return Objects.equals(valor, categoria.valor);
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
