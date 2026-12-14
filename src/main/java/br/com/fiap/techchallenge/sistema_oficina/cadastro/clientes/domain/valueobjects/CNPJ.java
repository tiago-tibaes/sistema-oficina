package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects;

import java.util.Objects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;

public final class CNPJ {
    private final String valor;

    private CNPJ(String valor) {
        this.valor = valor;
    }

    public static CNPJ criar(String cnpj) {
        String normalizado = normalizar(cnpj);
        if (!isValido(normalizado)) {
            throw new DomainException("CNPJ inválido");
        }
        return new CNPJ(normalizado);
    }

    public static CNPJ criarOuNulo(String cnpj) {
        if (cnpj == null || cnpj.trim().isEmpty()) {
            return null;
        }
        return criar(cnpj);
    }

    private static String normalizar(String cnpj) {
        if (cnpj == null) return "";
        return cnpj.replaceAll("[^0-9]", "");
    }

    private static boolean isValido(String cnpj) {
        if (cnpj == null) return false;
        String n = cnpj.replaceAll("[^0-9]", "");
        if (n.length() != 14) return false;
        if (n.chars().distinct().count() == 1) return false; 

        try {
            int d1 = calcularPrimeiroDigito(n.substring(0, 12));
            int d2 = calcularSegundoDigito(n.substring(0, 12) + d1);
            return n.equals(n.substring(0, 12) + d1 + d2);
        } catch (Exception e) {
            return false;
        }
    }

    private static int calcularPrimeiroDigito(String base) {
        int[] pesos = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int soma = 0;
        for (int i = 0; i < 12; i++) {
            soma += Character.digit(base.charAt(i), 10) * pesos[i];
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }

    private static int calcularSegundoDigito(String base) {
        int[] pesos = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int soma = 0;
        for (int i = 0; i < 13; i++) {
            soma += Character.digit(base.charAt(i), 10) * pesos[i];
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : (11 - resto);
    }

    public String getValor() {
        return valor;
    }

    public String getFormatado() {
        if (valor.length() != 14) return valor;
        return valor.substring(0, 2) + "." +
               valor.substring(2, 5) + "." +
               valor.substring(5, 8) + "/" +
               valor.substring(8, 12) + "-" +
               valor.substring(12, 14);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CNPJ cnpj = (CNPJ) o;
        return Objects.equals(valor, cnpj.valor);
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
