package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects;

import java.util.Objects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;

public final class CPF {
    private final String valor;

    private CPF(String valor) {
        this.valor = valor;
    }

    public static CPF criar(String cpf) {
        String normalizado = normalizar(cpf);
        if (!isValido(normalizado)) {
            throw new DomainException("CPF inválido");
        }
        return new CPF(normalizado);
    }

    private static String normalizar(String cpf) {
        if (cpf == null) return "";
        return cpf.replaceAll("[^0-9]", "");
    }

    private static boolean isValido(String cpf) {
        if (cpf == null) return false;
        String n = cpf.replaceAll("[^0-9]", "");
        if (n.length() != 11) return false;
        if (n.chars().distinct().count() == 1) return false; 

        try {
            int d1 = calcularDigito(n.substring(0, 9), 10);
            int d2 = calcularDigito(n.substring(0, 9) + d1, 11);
            return n.equals(n.substring(0, 9) + d1 + d2);
        } catch (Exception e) {
            return false;
        }
    }

    private static int calcularDigito(String base, int pesoInicial) {
        int soma = 0;
        int peso = pesoInicial;
        for (char c : base.toCharArray()) {
            soma += Character.digit(c, 10) * peso--;
        }
        int resto = soma % 11;
        int dig = 11 - resto;
        return (dig > 9) ? 0 : dig;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CPF cpf = (CPF) o;
        return Objects.equals(valor, cpf.valor);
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
