package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.EstoqueException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoMovimentacao;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class MovimentacaoEstoqueTest {

    @Test
    @DisplayName("Deve registrar entrada de estoque com sucesso")
    void deveRegistrarEntradaComSucesso() {
        UUID itemId = UUID.randomUUID();

        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.registrarEntrada(
                itemId,
                TipoItem.PECA,
                10,
                5,
                "Compra de peças"
        );

        assertNotNull(movimentacao.getId());
        assertEquals(itemId, movimentacao.getItemId());
        assertEquals(TipoItem.PECA, movimentacao.getTipoItem());
        assertEquals(TipoMovimentacao.ENTRADA, movimentacao.getTipoMovimentacao());
        assertEquals(10, movimentacao.getQuantidade());
        assertEquals(5, movimentacao.getQuantidadeAnterior());
        assertEquals(15, movimentacao.getQuantidadeAtual());
        assertEquals("Compra de peças", movimentacao.getObservacao());
        assertNotNull(movimentacao.getDtMovimentacao());
        assertTrue(movimentacao.isEntrada());
        assertFalse(movimentacao.isSaida());
    }

    @Test
    @DisplayName("Deve registrar saída de estoque com sucesso")
    void deveRegistrarSaidaComSucesso() {
        UUID itemId = UUID.randomUUID();

        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.registrarSaida(
                itemId,
                TipoItem.INSUMO,
                3,
                10,
                "Uso em OS #123"
        );

        assertNotNull(movimentacao.getId());
        assertEquals(itemId, movimentacao.getItemId());
        assertEquals(TipoItem.INSUMO, movimentacao.getTipoItem());
        assertEquals(TipoMovimentacao.SAIDA, movimentacao.getTipoMovimentacao());
        assertEquals(3, movimentacao.getQuantidade());
        assertEquals(10, movimentacao.getQuantidadeAnterior());
        assertEquals(7, movimentacao.getQuantidadeAtual());
        assertTrue(movimentacao.isSaida());
        assertFalse(movimentacao.isEntrada());
    }

    @Test
    @DisplayName("Deve lançar exceção ao registrar entrada com quantidade nula")
    void deveLancarExcecaoAoRegistrarEntradaComQuantidadeNula() {
        EstoqueException exception = assertThrows(EstoqueException.class,
                () -> MovimentacaoEstoque.registrarEntrada(
                        UUID.randomUUID(),
                        TipoItem.PECA,
                        null,
                        10,
                        "Teste"
                ));

        assertEquals("Quantidade deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao registrar entrada com quantidade zero")
    void deveLancarExcecaoAoRegistrarEntradaComQuantidadeZero() {
        EstoqueException exception = assertThrows(EstoqueException.class,
                () -> MovimentacaoEstoque.registrarEntrada(
                        UUID.randomUUID(),
                        TipoItem.PECA,
                        0,
                        10,
                        "Teste"
                ));

        assertEquals("Quantidade deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao registrar entrada com quantidade negativa")
    void deveLancarExcecaoAoRegistrarEntradaComQuantidadeNegativa() {
        EstoqueException exception = assertThrows(EstoqueException.class,
                () -> MovimentacaoEstoque.registrarEntrada(
                        UUID.randomUUID(),
                        TipoItem.PECA,
                        -5,
                        10,
                        "Teste"
                ));

        assertEquals("Quantidade deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao registrar saída sem estoque suficiente")
    void deveLancarExcecaoAoRegistrarSaidaSemEstoqueSuficiente() {
        EstoqueException exception = assertThrows(EstoqueException.class,
                () -> MovimentacaoEstoque.registrarSaida(
                        UUID.randomUUID(),
                        TipoItem.INSUMO,
                        20,
                        10,
                        "Teste"
                ));

        assertTrue(exception.getMessage().contains("Estoque insuficiente"));
    }

    @Test
    @DisplayName("Deve permitir saída que zera o estoque")
    void devePermitirSaidaQueZeraEstoque() {
        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.registrarSaida(
                UUID.randomUUID(),
                TipoItem.PECA,
                10,
                10,
                "Zera estoque"
        );

        assertEquals(0, movimentacao.getQuantidadeAtual());
    }

    @Test
    @DisplayName("Deve reconstituir movimentação da persistência")
    void deveReconstituirMovimentacaoDaPersistencia() {
        UUID id = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();

        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.reconstituir(
                id,
                itemId,
                TipoItem.PECA,
                TipoMovimentacao.ENTRADA,
                5,
                10,
                15,
                "Observação",
                java.time.LocalDateTime.now()
        );

        assertEquals(id, movimentacao.getId());
        assertEquals(itemId, movimentacao.getItemId());
    }
}
