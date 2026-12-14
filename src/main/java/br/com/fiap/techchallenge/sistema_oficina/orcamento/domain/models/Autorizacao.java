package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
public class Autorizacao {

    public enum TipoAutorizacao {
        APROVACAO("Aprovação"),
        REJEICAO("Rejeição");

        private final String descricao;

        TipoAutorizacao(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    private final UUID id;
    private final UUID orcamentoId;
    private final UUID clienteId;
    private final TipoAutorizacao tipo;
    private final String observacao;
    private final LocalDateTime dataAutorizacao;

    private Autorizacao(UUID id,
                        UUID orcamentoId,
                        UUID clienteId,
                        TipoAutorizacao tipo,
                        String observacao,
                        LocalDateTime dataAutorizacao) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.orcamentoId = Objects.requireNonNull(orcamentoId, "orcamentoId é obrigatório");
        this.clienteId = Objects.requireNonNull(clienteId, "clienteId é obrigatório");
        this.tipo = Objects.requireNonNull(tipo, "tipo é obrigatório");
        this.observacao = observacao;
        this.dataAutorizacao = Objects.requireNonNull(dataAutorizacao, "dataAutorizacao é obrigatória");
    }

    public static Autorizacao aprovar(UUID orcamentoId, UUID clienteId, String observacao) {
        return new Autorizacao(
                UUID.randomUUID(),
                orcamentoId,
                clienteId,
                TipoAutorizacao.APROVACAO,
                observacao,
                LocalDateTime.now()
        );
    }

    public static Autorizacao rejeitar(UUID orcamentoId, UUID clienteId, String motivo) {
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new OrcamentoException("Motivo da rejeição é obrigatório");
        }
        return new Autorizacao(
                UUID.randomUUID(),
                orcamentoId,
                clienteId,
                TipoAutorizacao.REJEICAO,
                motivo.trim(),
                LocalDateTime.now()
        );
    }

    public static Autorizacao reconstituir(UUID id,
                                            UUID orcamentoId,
                                            UUID clienteId,
                                            TipoAutorizacao tipo,
                                            String observacao,
                                            LocalDateTime dataAutorizacao) {
        return new Autorizacao(id, orcamentoId, clienteId, tipo, observacao, dataAutorizacao);
    }

    public boolean isAprovacao() {
        return TipoAutorizacao.APROVACAO.equals(tipo);
    }

    public boolean isRejeicao() {
        return TipoAutorizacao.REJEICAO.equals(tipo);
    }
}
