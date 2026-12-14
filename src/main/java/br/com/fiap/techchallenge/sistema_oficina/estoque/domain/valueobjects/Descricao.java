package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import java.util.Objects;

public class Descricao {

    private final String valor;

    private Descricao(String descricao) {
        this.valor = Objects.requireNonNull(descricao, "Descricao não pode ser nulo");
    }

    public static Descricao criar(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new PecaException("Descricao não pode ser vazio");
        }
        return new Descricao(descricao.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Descricao descricao = (Descricao) o;
        return Objects.equals(valor, descricao.valor);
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
