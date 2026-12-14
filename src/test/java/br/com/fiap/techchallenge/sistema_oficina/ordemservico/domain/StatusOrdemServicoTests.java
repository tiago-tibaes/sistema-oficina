package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.StatusOrdemServico;

public class StatusOrdemServicoTests {

    @Test
    @DisplayName("Deve criar status RECEBIDA via factory method")
    void criarStatusRecebida() {
        StatusOrdemServico status = StatusOrdemServico.recebida();
        assertEquals("RECEBIDA", status.getValor());
        assertEquals("Recebida", status.getDescricao());
    }

    @Test
    @DisplayName("Deve criar status EM_DIAGNOSTICO via factory method")
    void criarStatusEmDiagnostico() {
        StatusOrdemServico status = StatusOrdemServico.emDiagnostico();
        assertEquals("EM_DIAGNOSTICO", status.getValor());
        assertEquals("Em diagnóstico", status.getDescricao());
    }

    @Test
    @DisplayName("Deve criar status AGUARDANDO_APROVACAO via factory method")
    void criarStatusAguardandoAprovacao() {
        StatusOrdemServico status = StatusOrdemServico.aguardandoAprovacao();
        assertEquals("AGUARDANDO_APROVACAO", status.getValor());
        assertEquals("Aguardando aprovação", status.getDescricao());
    }

    @Test
    @DisplayName("Deve criar status EM_EXECUCAO via factory method")
    void criarStatusEmExecucao() {
        StatusOrdemServico status = StatusOrdemServico.emExecucao();
        assertEquals("EM_EXECUCAO", status.getValor());
        assertEquals("Em execução", status.getDescricao());
    }

    @Test
    @DisplayName("Deve criar status FINALIZADA via factory method")
    void criarStatusFinalizada() {
        StatusOrdemServico status = StatusOrdemServico.finalizada();
        assertEquals("FINALIZADA", status.getValor());
        assertEquals("Finalizada", status.getDescricao());
    }

    @Test
    @DisplayName("Deve criar status ENTREGUE via factory method")
    void criarStatusEntregue() {
        StatusOrdemServico status = StatusOrdemServico.entregue();
        assertEquals("ENTREGUE", status.getValor());
        assertEquals("Entregue", status.getDescricao());
    }

    @Test
    @DisplayName("Deve criar status via método criar com valor válido")
    void criarStatusComValorValido() {
        StatusOrdemServico status = StatusOrdemServico.criar("recebida");
        assertEquals("RECEBIDA", status.getValor());
    }

    @Test
    @DisplayName("Deve normalizar valor para uppercase")
    void normalizarValor() {
        StatusOrdemServico status = StatusOrdemServico.criar("em_diagnostico");
        assertEquals("EM_DIAGNOSTICO", status.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar status vazio")
    void rejeitarStatusVazio() {
        assertThrows(DomainException.class, () -> StatusOrdemServico.criar(""));
        assertThrows(DomainException.class, () -> StatusOrdemServico.criar("   "));
        assertThrows(DomainException.class, () -> StatusOrdemServico.criar(null));
    }

    @Test
    @DisplayName("Deve rejeitar status inválido")
    void rejeitarStatusInvalido() {
        DomainException ex = assertThrows(DomainException.class,
            () -> StatusOrdemServico.criar("INVALIDO"));
        assertTrue(ex.getMessage().contains("Status inválido"));
    }

    @Test
    @DisplayName("Dois status com mesmo valor devem ser iguais")
    void statusIguais() {
        StatusOrdemServico s1 = StatusOrdemServico.recebida();
        StatusOrdemServico s2 = StatusOrdemServico.criar("RECEBIDA");
        assertEquals(s1, s2);
        assertEquals(s1.hashCode(), s2.hashCode());
    }

    @Test
    @DisplayName("Dois status com valores diferentes não devem ser iguais")
    void statusDiferentes() {
        StatusOrdemServico s1 = StatusOrdemServico.recebida();
        StatusOrdemServico s2 = StatusOrdemServico.finalizada();
        assertNotEquals(s1, s2);
    }

    @Test
    @DisplayName("toString deve retornar o valor")
    void toStringRetornaValor() {
        StatusOrdemServico status = StatusOrdemServico.recebida();
        assertEquals("RECEBIDA", status.toString());
    }
}
