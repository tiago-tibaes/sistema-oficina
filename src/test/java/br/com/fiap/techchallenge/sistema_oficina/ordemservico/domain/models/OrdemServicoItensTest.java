package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrdemServicoItensTest {

    private static final UUID CLIENTE_ID = UUID.randomUUID();
    private static final UUID VEICULO_ID = UUID.randomUUID();

    @Test
    @DisplayName("Deve criar OS com itens e calcular valor total automaticamente")
    void deveCriarOsComItensECalcularTotal() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Revisão completa");

        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("100.00"));
        os.adicionarItem(TipoItemOS.PECA, UUID.randomUUID(), "Filtro de óleo", 1, new BigDecimal("50.00"));
        os.adicionarItem(TipoItemOS.INSUMO, UUID.randomUUID(), "Óleo 5W30", 4, new BigDecimal("40.00"));

        assertEquals(3, os.getItens().size());
        assertEquals(new BigDecimal("310.00"), os.getValorTotal());
        assertTrue(os.possuiItens());
    }

    @Test
    @DisplayName("Deve adicionar item e retornar o item criado")
    void deveAdicionarItemERetornar() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        UUID itemId = UUID.randomUUID();

        ItemOrdemServico item = os.adicionarItem(TipoItemOS.SERVICO, itemId, "Alinhamento", 1, new BigDecimal("80.00"));

        assertNotNull(item.getId());
        assertEquals(os.getId(), item.getOrdemServicoId());
        assertEquals(TipoItemOS.SERVICO, item.getTipoItem());
        assertEquals("Alinhamento", item.getDescricao());
    }

    @Test
    @DisplayName("Deve remover item e recalcular valor total")
    void deveRemoverItemERecalcularTotal() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        ItemOrdemServico item1 = os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço 1", 1, new BigDecimal("100.00"));
        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço 2", 1, new BigDecimal("50.00"));

        assertEquals(new BigDecimal("150.00"), os.getValorTotal());

        os.removerItem(item1.getId());

        assertEquals(1, os.getItens().size());
        assertEquals(new BigDecimal("50.00"), os.getValorTotal());
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover item inexistente")
    void deveLancarExcecaoAoRemoverItemInexistente() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");

        assertThrows(DomainException.class, () -> os.removerItem(UUID.randomUUID()));
    }

    @Test
    @DisplayName("Não deve permitir adicionar itens em OS com status diferente de RECEBIDA ou EM_DIAGNOSTICO")
    void naoDevePermitirAdicionarItensEmStatusInvalido() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço", 1, new BigDecimal("100.00"));
        os.iniciarDiagnostico();
        os.aguardarAprovacao();

        assertThrows(DomainException.class, () ->
                os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Novo serviço", 1, BigDecimal.TEN));
    }

    @Test
    @DisplayName("Deve permitir adicionar itens em status EM_DIAGNOSTICO")
    void devePermitirAdicionarItensEmDiagnostico() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        os.iniciarDiagnostico();

        ItemOrdemServico item = os.adicionarItem(TipoItemOS.PECA, UUID.randomUUID(), "Nova peça", 1, new BigDecimal("200.00"));

        assertNotNull(item);
        assertEquals(1, os.getItens().size());
    }

    @Test
    @DisplayName("Deve retornar lista imutável de itens")
    void deveRetornarListaImutavelDeItens() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço", 1, BigDecimal.TEN);

        assertThrows(UnsupportedOperationException.class, () ->
                os.getItens().add(ItemOrdemServico.criar(os.getId(), TipoItemOS.PECA, UUID.randomUUID(), "X", 1, BigDecimal.ONE)));
    }

    @Test
    @DisplayName("Deve registrar tempo de início e fim de execução")
    void deveRegistrarTempoDeExecucao() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço", 1, new BigDecimal("100.00"));
        os.iniciarDiagnostico();
        os.aguardarAprovacao();

        assertNull(os.getDtInicioExecucao());
        os.iniciarExecucao();
        assertNotNull(os.getDtInicioExecucao());

        assertNull(os.getDtFimExecucao());
        os.finalizar();
        assertNotNull(os.getDtFimExecucao());

        assertNotNull(os.getTempoExecucaoMinutos());
    }

    @Test
    @DisplayName("Deve identificar OS aguardando aprovação")
    void deveIdentificarOsAguardandoAprovacao() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço", 1, new BigDecimal("100.00"));

        assertFalse(os.isAguardandoAprovacao());

        os.iniciarDiagnostico();
        os.aguardarAprovacao();

        assertTrue(os.isAguardandoAprovacao());
    }

    @Test
    @DisplayName("Deve identificar OS finalizada")
    void deveIdentificarOsFinalizada() {
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Serviço");
        os.adicionarItem(TipoItemOS.SERVICO, UUID.randomUUID(), "Serviço", 1, new BigDecimal("100.00"));
        os.iniciarDiagnostico();
        os.aguardarAprovacao();
        os.iniciarExecucao();

        assertFalse(os.isFinalizada());

        os.finalizar();
        assertTrue(os.isFinalizada());

        os.entregar();
        assertTrue(os.isFinalizada());
    }
}
