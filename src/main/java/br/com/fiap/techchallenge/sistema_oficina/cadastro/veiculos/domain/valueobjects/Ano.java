package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects;

import java.time.Year;
import java.util.Objects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;

public final class Ano {
    private final Integer valor;

    private Ano(Integer valor) {
        this.valor = Objects.requireNonNull(valor, "Ano não pode ser nulo");
    }

    public static Ano criar(Integer ano) {
        if (!isValido(ano)) {
            throw new DomainException("Ano inválido");
        }
        return new Ano(ano);
    }

    private static boolean isValido(Integer ano) {
        if (ano == null) return false;
        int anoAtual = Year.now().getValue();
        return ano >= 1900 && ano <= anoAtual + 1;
    }

    public Integer getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ano ano = (Ano) o;
        return Objects.equals(valor, ano.valor);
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
