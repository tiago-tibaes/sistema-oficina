package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;

import java.util.Objects;

public class Nome {

    private final String valor;

    private Nome(String nome) {
        this.valor = Objects.requireNonNull(nome, "Nome não pode ser nulo");
    }

    public static Nome criar(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new PecaException("Nome não pode ser vazia");
        }
        return new Nome(nome.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Nome nome = (Nome) o;
        return Objects.equals(valor, nome.valor);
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
