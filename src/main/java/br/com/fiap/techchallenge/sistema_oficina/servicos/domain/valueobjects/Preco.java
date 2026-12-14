package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;

import java.math.BigDecimal;
import java.util.Objects;

public final class Preco {

    private final BigDecimal valor;

    private Preco(BigDecimal preco) {
        this.valor = Objects.requireNonNull(preco, "Preço não pode ser nulo");
    }

    public static Preco criar(BigDecimal preco) {
        if (preco == null) {
            throw new ServicoException("Preço do serviço não pode ser nulo");
        }
        if (preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new ServicoException("Preço do serviço não pode ser negativo");
        }
        return new Preco(preco);
    }

    public BigDecimal getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Preco preco = (Preco) o;
        return Objects.equals(valor, preco.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}
