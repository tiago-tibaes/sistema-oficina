package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class Quantidade {

    private final Integer valor;

    private Quantidade(Integer valor) {
        this.valor = Objects.requireNonNull(valor, "Quantidade não pode ser nula");
    }

    public static Quantidade adicionar(Integer quantidade) {
        if (!isValido(quantidade)) {
            throw new PecaException("Quantidade inválida");
        }

        return new Quantidade(quantidade);
    }

    private static boolean isValido(Integer valor) {
        return (valor != null) && (valor >= 0);
    }

    public Integer getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Quantidade quantidade = (Quantidade) o;
        return Objects.equals(valor, quantidade.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return String.valueOf(valor);
    }

}
