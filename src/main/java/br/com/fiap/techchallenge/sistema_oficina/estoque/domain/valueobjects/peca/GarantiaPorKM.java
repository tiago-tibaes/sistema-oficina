package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.Objects;

@Getter
public class GarantiaPorKM {

    private final Integer valor;

    private GarantiaPorKM(Integer valor) {
        this.valor = Objects.requireNonNull(valor, "Quantidade de KM não pode ser nula");
    }

    public static GarantiaPorKM adicionar(Integer qtdKm) {
        if (!isValido(qtdKm)) {
            throw new PecaException("Quantidade de KM inválida");
        }

        return new GarantiaPorKM(qtdKm);
    }

    private static boolean isValido(Integer valor) {
        return (valor != null) && (valor >= 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GarantiaPorKM qtdKm = (GarantiaPorKM) o;
        return Objects.equals(valor, qtdKm.valor);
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
