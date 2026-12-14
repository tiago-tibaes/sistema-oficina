package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Viscosidade {

    private final String valor;

    private Viscosidade(String viscosidade) {
        this.valor = Objects.requireNonNull(viscosidade, "Viscosidade não pode ser nulo");
    }

    public static Viscosidade criar(String viscosidade) {
        if (viscosidade == null || viscosidade.trim().isEmpty()) {
            throw new PecaException("Viscosidade não pode ser vazia");
        }
        return new Viscosidade(viscosidade.trim());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Viscosidade viscosidade = (Viscosidade) o;
        return Objects.equals(valor, viscosidade.valor);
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
