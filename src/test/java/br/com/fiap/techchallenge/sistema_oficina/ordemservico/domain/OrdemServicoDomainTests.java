package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class OrdemServicoDomainTests {

    private static final UUID CLIENTE_ID = UUID.randomUUID();
    private static final UUID VEICULO_ID = UUID.randomUUID();

    @Test
    @DisplayName("Deve criar ordem de serviço ativa com dados válidos")
    void criarOrdemServicoValida() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00"));

        assertNotNull(os.getId());
        assertEquals(CLIENTE_ID, os.getClienteId());
        assertEquals(VEICULO_ID, os.getVeiculoId());
        assertEquals("Troca de óleo", os.getDescricao());
        assertEquals(new BigDecimal("150.00"), os.getValorTotal());
        assertEquals("RECEBIDA", os.getStatus().getValor());
        assertTrue(os.isAtiva());
        assertNotNull(os.getDtCriacao());
        assertNull(os.getDtAtualizacao());
        assertNull(os.getDtExclusao());
    }

    @Test
    @DisplayName("Deve rejeitar criação com descrição vazia")
    void rejeitarDescricaoVazia() {
        assertThrows(DomainException.class,
            () -> OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "", new BigDecimal("100.00")));
        assertThrows(DomainException.class,
            () -> OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "   ", new BigDecimal("100.00")));
        assertThrows(DomainException.class,
            () -> OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, null, new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Deve aceitar criação com valor total nulo (default para ZERO)")
    void aceitarValorTotalNulo() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", null);
        assertEquals(BigDecimal.ZERO, os.getValorTotal());
    }

    @Test
    @DisplayName("Deve rejeitar criação com valor total negativo")
    void rejeitarValorTotalNegativo() {
        assertThrows(DomainException.class,
            () -> OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("-50.00")));
    }

    @Test
    @DisplayName("Deve rejeitar criação com clienteId nulo")
    void rejeitarClienteIdNulo() {
        assertThrows(NullPointerException.class,
            () -> OrdemServico.criarNova(null, VEICULO_ID, "Serviço", new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Deve rejeitar criação com veiculoId nulo")
    void rejeitarVeiculoIdNulo() {
        assertThrows(NullPointerException.class,
            () -> OrdemServico.criarNova(CLIENTE_ID, null, "Serviço", new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Deve permitir atualização de descrição")
    void atualizarDescricao() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00"));

        os.atualizarDescricao("Troca de óleo e filtro");

        assertEquals("Troca de óleo e filtro", os.getDescricao());
        assertNotNull(os.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve permitir atualização de valor total")
    void atualizarValorTotal() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00"));

        os.atualizarValorTotal(new BigDecimal("200.00"));

        assertEquals(new BigDecimal("200.00"), os.getValorTotal());
        assertNotNull(os.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve seguir fluxo correto de status: RECEBIDA -> EM_DIAGNOSTICO")
    void fluxoStatusRecebidaParaDiagnostico() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));

        os.iniciarDiagnostico();

        assertEquals("EM_DIAGNOSTICO", os.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve seguir fluxo correto de status: EM_DIAGNOSTICO -> AGUARDANDO_APROVACAO")
    void fluxoStatusDiagnosticoParaAguardando() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));
        os.iniciarDiagnostico();

        os.aguardarAprovacao();

        assertEquals("AGUARDANDO_APROVACAO", os.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve seguir fluxo correto de status: AGUARDANDO_APROVACAO -> EM_EXECUCAO")
    void fluxoStatusAguardandoParaExecucao() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));
        os.iniciarDiagnostico();
        os.aguardarAprovacao();

        os.iniciarExecucao();

        assertEquals("EM_EXECUCAO", os.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve seguir fluxo correto de status: EM_EXECUCAO -> FINALIZADA")
    void fluxoStatusExecucaoParaFinalizada() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));
        os.iniciarDiagnostico();
        os.aguardarAprovacao();
        os.iniciarExecucao();

        os.finalizar();

        assertEquals("FINALIZADA", os.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve seguir fluxo correto de status: FINALIZADA -> ENTREGUE")
    void fluxoStatusFinalizadaParaEntregue() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));
        os.iniciarDiagnostico();
        os.aguardarAprovacao();
        os.iniciarExecucao();
        os.finalizar();

        os.entregar();

        assertEquals("ENTREGUE", os.getStatus().getValor());
    }

    @Test
    @DisplayName("Deve rejeitar transição inválida de status: RECEBIDA -> AGUARDANDO_APROVACAO")
    void rejeitarTransicaoInvalidaRecebidaParaAguardando() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));

        DomainException ex = assertThrows(DomainException.class, os::aguardarAprovacao);
        assertTrue(ex.getMessage().contains("EM_DIAGNOSTICO"));
    }

    @Test
    @DisplayName("Deve rejeitar transição inválida de status: RECEBIDA -> EM_EXECUCAO")
    void rejeitarTransicaoInvalidaRecebidaParaExecucao() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));

        DomainException ex = assertThrows(DomainException.class, os::iniciarExecucao);
        assertTrue(ex.getMessage().contains("AGUARDANDO_APROVACAO"));
    }

    @Test
    @DisplayName("Deve rejeitar transição inválida de status: RECEBIDA -> FINALIZADA")
    void rejeitarTransicaoInvalidaRecebidaParaFinalizada() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));

        DomainException ex = assertThrows(DomainException.class, os::finalizar);
        assertTrue(ex.getMessage().contains("EM_EXECUCAO"));
    }

    @Test
    @DisplayName("Deve rejeitar transição inválida de status: RECEBIDA -> ENTREGUE")
    void rejeitarTransicaoInvalidaRecebidaParaEntregue() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));

        DomainException ex = assertThrows(DomainException.class, os::entregar);
        assertTrue(ex.getMessage().contains("FINALIZADA"));
    }

    @Test
    @DisplayName("Soft delete deve marcar OS como inativa")
    void softDelete() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));

        os.excluir();

        assertFalse(os.isAtiva());
        assertNotNull(os.getDtExclusao());
    }

    @Test
    @DisplayName("Restaurar deve marcar OS como ativa novamente")
    void restaurar() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço", new BigDecimal("100.00"));
        os.excluir();

        os.restaurar();

        assertTrue(os.isAtiva());
        assertNull(os.getDtExclusao());
    }

    @Test
    @DisplayName("Deve reconstituir OS existente com todos os dados")
    void reconstituirOS() {
        UUID id = UUID.randomUUID();
        java.time.LocalDateTime dtCriacao = java.time.LocalDateTime.now().minusDays(1);
        java.time.LocalDateTime dtAtualizacao = java.time.LocalDateTime.now();

        OrdemServico os = OrdemServico.reconstituir(
            id, CLIENTE_ID, VEICULO_ID, "Serviço reconstituído",
            new BigDecimal("250.00"), "EM_EXECUCAO",
            dtCriacao, dtAtualizacao, null
        );

        assertEquals(id, os.getId());
        assertEquals("EM_EXECUCAO", os.getStatus().getValor());
        assertEquals(dtCriacao, os.getDtCriacao());
        assertEquals(dtAtualizacao, os.getDtAtualizacao());
    }
}
