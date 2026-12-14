package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;

import java.util.Objects;

public class TipoBase {

    private final String valor;

    private TipoBase(String tipoBase) {
        this.valor = Objects.requireNonNull(tipoBase, "TipoBase não pode ser nulo");
    }

    public static TipoBase criar(String tipoBase) {
        if (tipoBase == null || tipoBase.trim().isEmpty()) {
            throw new PecaException("Especificacao não pode ser vazia");
        }
        return new TipoBase(tipoBase.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TipoBase tipoBase = (TipoBase) o;
        return Objects.equals(valor, tipoBase.valor);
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
