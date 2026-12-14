package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Categoria {

    private final String valor;

    private Categoria(String categoria) {
        this.valor = Objects.requireNonNull(categoria, "Categoria não pode ser nulo");
    }

    public static Categoria criar(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new PecaException("Categoria não pode ser vazia");
        }
        return new Categoria(categoria.trim());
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
