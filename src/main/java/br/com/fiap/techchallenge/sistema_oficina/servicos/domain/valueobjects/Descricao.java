package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;

import java.util.Objects;

public final class Descricao {

    private final String valor;

    private Descricao(String descricao) {
        this.valor = Objects.requireNonNull(descricao, "Descrição não pode ser nula");
    }

    public static Descricao criar(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new ServicoException("Descrição do serviço não pode ser vazia");
        }
        if (descricao.trim().length() > 500) {
            throw new ServicoException("Descrição do serviço não pode ter mais de 500 caracteres");
        }
        return new Descricao(descricao.trim());
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Descricao descricao = (Descricao) o;
        return Objects.equals(valor, descricao.valor);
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
