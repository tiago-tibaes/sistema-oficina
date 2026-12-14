package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;

import java.util.Objects;

public final class TempoEstimado {

    private final Integer valor;

    private TempoEstimado(Integer minutos) {
        this.valor = Objects.requireNonNull(minutos, "Tempo estimado não pode ser nulo");
    }

    public static TempoEstimado criar(Integer minutos) {
        if (minutos == null) {
            throw new ServicoException("Tempo estimado do serviço não pode ser nulo");
        }
        if (minutos <= 0) {
            throw new ServicoException("Tempo estimado do serviço deve ser maior que zero");
        }
        if (minutos > 2880) { 
            throw new ServicoException("Tempo estimado do serviço não pode ser maior que 48 horas (2880 minutos)");
        }
        return new TempoEstimado(minutos);
    }

    public Integer getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TempoEstimado that = (TempoEstimado) o;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor + " minutos";
    }
}
