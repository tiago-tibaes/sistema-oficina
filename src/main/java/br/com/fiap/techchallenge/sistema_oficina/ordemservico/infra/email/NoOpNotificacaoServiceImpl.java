package br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.email;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.ports.NotificacaoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Profile("test")
public class NoOpNotificacaoServiceImpl implements NotificacaoService {

    private static final Logger log = LoggerFactory.getLogger(NoOpNotificacaoServiceImpl.class);

    @Override
    public void notificarAguardandoAprovacao(UUID ordemServicoId, String nomeCliente,
                                              String emailCliente, UUID clienteId, BigDecimal valorTotal) {
        log.info("[TEST] Notificação de aprovação simulada para OS {} -> {}", ordemServicoId, emailCliente);
    }
}
