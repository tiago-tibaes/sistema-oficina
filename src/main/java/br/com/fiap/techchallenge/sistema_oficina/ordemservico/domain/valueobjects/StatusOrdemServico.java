package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects;

import java.util.Objects;
import java.util.Set;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;

public final class StatusOrdemServico {

    public static final String RECEBIDA = "RECEBIDA";
    public static final String EM_DIAGNOSTICO = "EM_DIAGNOSTICO";
    public static final String AGUARDANDO_APROVACAO = "AGUARDANDO_APROVACAO";
    public static final String EM_EXECUCAO = "EM_EXECUCAO";
    public static final String FINALIZADA = "FINALIZADA";
    public static final String ENTREGUE = "ENTREGUE";

    private static final Set<String> VALORES_VALIDOS = Set.of(
        RECEBIDA, EM_DIAGNOSTICO, AGUARDANDO_APROVACAO, EM_EXECUCAO, FINALIZADA, ENTREGUE
    );

    private final String valor;

    private StatusOrdemServico(String valor) {
        this.valor = Objects.requireNonNull(valor, "Status não pode ser nulo");
    }

    public static StatusOrdemServico criar(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new DomainException("Status não pode ser vazio");
        }
        String normalizado = status.trim().toUpperCase();
        if (!VALORES_VALIDOS.contains(normalizado)) {
            throw new DomainException("Status inválido: " + status);
        }
        return new StatusOrdemServico(normalizado);
    }

    public static StatusOrdemServico recebida() {
        return new StatusOrdemServico(RECEBIDA);
    }

    public static StatusOrdemServico emDiagnostico() {
        return new StatusOrdemServico(EM_DIAGNOSTICO);
    }

    public static StatusOrdemServico aguardandoAprovacao() {
        return new StatusOrdemServico(AGUARDANDO_APROVACAO);
    }

    public static StatusOrdemServico emExecucao() {
        return new StatusOrdemServico(EM_EXECUCAO);
    }

    public static StatusOrdemServico finalizada() {
        return new StatusOrdemServico(FINALIZADA);
    }

    public static StatusOrdemServico entregue() {
        return new StatusOrdemServico(ENTREGUE);
    }

    public String getValor() {
        return valor;
    }

    public String getDescricao() {
        return switch (valor) {
            case RECEBIDA -> "Recebida";
            case EM_DIAGNOSTICO -> "Em diagnóstico";
            case AGUARDANDO_APROVACAO -> "Aguardando aprovação";
            case EM_EXECUCAO -> "Em execução";
            case FINALIZADA -> "Finalizada";
            case ENTREGUE -> "Entregue";
            default -> valor;
        };
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StatusOrdemServico that = (StatusOrdemServico) o;
        return Objects.equals(valor, that.valor);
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
