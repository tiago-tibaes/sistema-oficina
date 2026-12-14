package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ItemOrdemServicoTest {

    private static final UUID ORDEM_SERVICO_ID = UUID.randomUUID();
    private static final UUID ITEM_ID = UUID.randomUUID();

    @Test
    @DisplayName("Deve criar item de ordem de serviço com dados válidos")
    void deveCriarItemComDadosValidos() {
        ItemOrdemServico item = ItemOrdemServico.criar(
                ORDEM_SERVICO_ID,
                TipoItemOS.SERVICO,
                ITEM_ID,
                "Troca de óleo",
                1,
                new BigDecimal("150.00")
        );

        assertNotNull(item.getId());
        assertEquals(ORDEM_SERVICO_ID, item.getOrdemServicoId());
        assertEquals(TipoItemOS.SERVICO, item.getTipoItem());
        assertEquals(ITEM_ID, item.getItemId());
        assertEquals("Troca de óleo", item.getDescricao());
        assertEquals(1, item.getQuantidade());
        assertEquals(new BigDecimal("150.00"), item.getValorUnitario());
        assertEquals(new BigDecimal("150.00"), item.getValorTotal());
    }

    @Test
    @DisplayName("Deve calcular valor total corretamente com quantidade maior que 1")
    void deveCalcularValorTotalCorreto() {
        ItemOrdemServico item = ItemOrdemServico.criar(
                ORDEM_SERVICO_ID,
                TipoItemOS.PECA,
                ITEM_ID,
                "Pneu 205/55R16",
                4,
                new BigDecimal("500.00")
        );

        assertEquals(new BigDecimal("2000.00"), item.getValorTotal());
    }

    @Test
    @DisplayName("Deve identificar tipo de item corretamente")
    void deveIdentificarTipoItemCorretamente() {
        ItemOrdemServico servico = ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Serviço", 1, BigDecimal.TEN);
        ItemOrdemServico peca = ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.PECA, ITEM_ID, "Peça", 1, BigDecimal.TEN);
        ItemOrdemServico insumo = ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.INSUMO, ITEM_ID, "Insumo", 1, BigDecimal.TEN);

        assertTrue(servico.isServico());
        assertFalse(servico.isPeca());
        assertFalse(servico.isInsumo());

        assertTrue(peca.isPeca());
        assertFalse(peca.isServico());
        assertFalse(peca.isInsumo());

        assertTrue(insumo.isInsumo());
        assertFalse(insumo.isServico());
        assertFalse(insumo.isPeca());
    }

    @Test
    @DisplayName("Deve lançar exceção para descrição vazia")
    void deveLancarExcecaoParaDescricaoVazia() {
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "", 1, BigDecimal.TEN));
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "   ", 1, BigDecimal.TEN));
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, null, 1, BigDecimal.TEN));
    }

    @Test
    @DisplayName("Deve lançar exceção para quantidade inválida")
    void deveLancarExcecaoParaQuantidadeInvalida() {
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Serviço", 0, BigDecimal.TEN));
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Serviço", -1, BigDecimal.TEN));
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Serviço", null, BigDecimal.TEN));
    }

    @Test
    @DisplayName("Deve lançar exceção para valor unitário inválido")
    void deveLancarExcecaoParaValorUnitarioInvalido() {
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Serviço", 1, new BigDecimal("-10.00")));
        assertThrows(DomainException.class, () -> ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Serviço", 1, null));
    }

    @Test
    @DisplayName("Deve aceitar valor unitário zero")
    void deveAceitarValorUnitarioZero() {
        ItemOrdemServico item = ItemOrdemServico.criar(
                ORDEM_SERVICO_ID, TipoItemOS.SERVICO, ITEM_ID, "Cortesia", 1, BigDecimal.ZERO);

        assertEquals(BigDecimal.ZERO, item.getValorUnitario());
        assertEquals(BigDecimal.ZERO, item.getValorTotal());
    }

    @Test
    @DisplayName("Deve reconstituir item corretamente")
    void deveReconstituirItemCorretamente() {
        UUID id = UUID.randomUUID();
        ItemOrdemServico item = ItemOrdemServico.reconstituir(
                id, ORDEM_SERVICO_ID, TipoItemOS.PECA, ITEM_ID, "Pneu", 4, new BigDecimal("500.00"));

        assertEquals(id, item.getId());
        assertEquals(ORDEM_SERVICO_ID, item.getOrdemServicoId());
        assertEquals(new BigDecimal("2000.00"), item.getValorTotal());
    }
}
