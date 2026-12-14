package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class GarantiaPorTempo {

    private final Integer valor;

    private GarantiaPorTempo(Integer valor) {
        this.valor = Objects.requireNonNull(valor, "Quantidade de meses não pode ser nula");
    }

    public static GarantiaPorTempo adicionar(Integer qtdMeses) {
        if (!isValido(qtdMeses)) {
            throw new PecaException("Quantidade de meses inválida");
        }

        return new GarantiaPorTempo(qtdMeses);
    }

    private static boolean isValido(Integer valor) {
        return (valor != null) && (valor >= 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GarantiaPorTempo qtdMeses = (GarantiaPorTempo) o;
        return Objects.equals(valor, qtdMeses.valor);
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
