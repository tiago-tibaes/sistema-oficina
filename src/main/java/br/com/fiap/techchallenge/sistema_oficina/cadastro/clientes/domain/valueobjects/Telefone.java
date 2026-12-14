package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects;

import java.util.Objects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;

public final class Telefone {
    private final String valor;

    private Telefone(String valor) {
        this.valor = valor;
    }

    public static Telefone criar(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            return null;
        }

        String normalizado = normalizar(telefone);
        if (!isValido(normalizado)) {
            throw new DomainException("Telefone inválido");
        }
        return new Telefone(normalizado);
    }

    private static String normalizar(String telefone) {
        if (telefone == null) return "";
        return telefone.replaceAll("[^0-9]", "");
    }

    private static boolean isValido(String telefone) {
        if (telefone == null || telefone.isEmpty()) return false;
        int tamanho = telefone.length();
        return tamanho >= 10 && tamanho <= 11;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Telefone telefone = (Telefone) o;
        return Objects.equals(valor, telefone.valor);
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
