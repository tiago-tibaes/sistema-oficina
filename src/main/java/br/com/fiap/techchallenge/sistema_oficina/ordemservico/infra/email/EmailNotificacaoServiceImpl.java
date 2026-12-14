package br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.email;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.ports.NotificacaoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.math.BigDecimal;
import java.util.UUID;

@Service
@Profile({"dev", "prod"})
public class EmailNotificacaoServiceImpl implements NotificacaoService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificacaoServiceImpl.class);

    private final JavaMailSender mailSender;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    @Value("${spring.mail.username:noreply@oficina.com}")
    private String remetente;

    public EmailNotificacaoServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void notificarAguardandoAprovacao(UUID ordemServicoId, String nomeCliente,
                                              String emailCliente, UUID clienteId, BigDecimal valorTotal) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(remetente);
            helper.setTo(emailCliente);
            helper.setSubject("Aprovação de Orçamento - Ordem de Serviço #" + ordemServicoId);

            String urlAprovar = baseUrl + "/api/ordens-servico/" + ordemServicoId
                    + "/email-aprovacao?acao=APROVAR&clienteId=" + clienteId;
            String urlRejeitar = baseUrl + "/api/ordens-servico/" + ordemServicoId
                    + "/email-aprovacao?acao=REJEITAR&clienteId=" + clienteId;

            String corpo = "<html><body>"
                    + "<h2>Olá, " + nomeCliente + "!</h2>"
                    + "<p>O orçamento da sua Ordem de Serviço está pronto para aprovação.</p>"
                    + "<p><strong>OS:</strong> " + ordemServicoId + "</p>"
                    + "<p><strong>Valor total:</strong> R$ " + valorTotal + "</p>"
                    + "<p>Clique em um dos links abaixo para responder:</p>"
                    + "<p><a href=\"" + urlAprovar + "\" style=\"color:green;\">✔ APROVAR ORÇAMENTO</a></p>"
                    + "<p><a href=\"" + urlRejeitar + "\" style=\"color:red;\">✘ REJEITAR ORÇAMENTO</a></p>"
                    + "<p>Caso tenha dúvidas, entre em contato com a oficina.</p>"
                    + "</body></html>";

            helper.setText(corpo, true);
            mailSender.send(message);

            log.info("Email de aprovação enviado para {} - OS {}", emailCliente, ordemServicoId);
        } catch (MessagingException e) {
            log.error("Erro ao enviar email de aprovação para OS {}: {}", ordemServicoId, e.getMessage());
        }
    }
}
