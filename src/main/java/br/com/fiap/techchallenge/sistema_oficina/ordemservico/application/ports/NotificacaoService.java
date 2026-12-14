package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.ports;

import java.math.BigDecimal;
import java.util.UUID;

public interface NotificacaoService {
    void notificarAguardandoAprovacao(UUID ordemServicoId, String nomeCliente, String emailCliente,
                                      UUID clienteId, BigDecimal valorTotal);
}
