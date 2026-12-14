package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Especificacao {

    private final String valor;

    private Especificacao(String especificacao) {
        this.valor = Objects.requireNonNull(especificacao, "Especificacao não pode ser nulo");
    }

    public static Especificacao criar(String especificacao) {
        if (especificacao == null || especificacao.trim().isEmpty()) {
            throw new PecaException("Especificacao não pode ser vazia");
        }
        return new Especificacao(especificacao.trim());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Especificacao especificacao = (Especificacao) o;
        return Objects.equals(valor, especificacao.valor);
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
