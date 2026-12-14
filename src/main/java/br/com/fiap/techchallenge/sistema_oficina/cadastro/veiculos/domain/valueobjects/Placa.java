package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects;

import java.util.Objects;
import java.util.regex.Pattern;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;

public final class Placa {
    private final String valor;

    private static final Pattern PLACA_PATTERN = Pattern.compile(
            "^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$");

    private Placa(String valor) {
        this.valor = Objects.requireNonNull(valor, "Placa não pode ser nula");
    }

    public static Placa criar(String placa) {
        String normalizada = normalizar(placa);
        if (!isValida(normalizada)) {
            throw new DomainException("Placa inválida");
        }
        return new Placa(normalizada);
    }

    private static String normalizar(String placa) {
        if (placa == null) return "";
        return placa.toUpperCase().replaceAll("[^A-Z0-9]", "");
    }

    private static boolean isValida(String placa) {
        if (placa == null || placa.isEmpty()) return false;
        return PLACA_PATTERN.matcher(placa).matches();
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Placa placa = (Placa) o;
        return Objects.equals(valor, placa.valor);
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
