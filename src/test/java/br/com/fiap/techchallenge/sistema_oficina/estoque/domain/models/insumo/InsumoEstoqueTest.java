package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InsumoEstoqueTest {

    private Insumo insumo;

    @BeforeEach
    void setUp() {
        insumo = Insumo.criar(
                "Óleo Motor",
                "Mobil",
                2023,
                "Óleo sintético 5W30",
                "Sintético",
                "5W30",
                "MOB5W30",
                "API SN Plus",
                12,
                20
        );
    }

    @Test
    @DisplayName("Deve adicionar estoque com sucesso")
    void deveAdicionarEstoqueComSucesso() {
        Integer quantidadeInicial = insumo.getQuantidadeEmEstoque();

        insumo.adicionarEstoque(10);

        assertEquals(quantidadeInicial + 10, insumo.getQuantidadeEmEstoque());
        assertNotNull(insumo.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve retirar estoque com sucesso")
    void deveRetirarEstoqueComSucesso() {
        Integer quantidadeInicial = insumo.getQuantidadeEmEstoque();

        insumo.retirarEstoque(5);

        assertEquals(quantidadeInicial - 5, insumo.getQuantidadeEmEstoque());
        assertNotNull(insumo.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar quantidade nula")
    void deveLancarExcecaoAoAdicionarQuantidadeNula() {
        InsumoException exception = assertThrows(InsumoException.class,
                () -> insumo.adicionarEstoque(null));

        assertEquals("Quantidade de entrada deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar quantidade zero")
    void deveLancarExcecaoAoAdicionarQuantidadeZero() {
        InsumoException exception = assertThrows(InsumoException.class,
                () -> insumo.adicionarEstoque(0));

        assertEquals("Quantidade de entrada deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar quantidade negativa")
    void deveLancarExcecaoAoAdicionarQuantidadeNegativa() {
        InsumoException exception = assertThrows(InsumoException.class,
                () -> insumo.adicionarEstoque(-5));

        assertEquals("Quantidade de entrada deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando estoque insuficiente")
    void deveLancarExcecaoQuandoEstoqueInsuficiente() {
        InsumoException exception = assertThrows(InsumoException.class,
                () -> insumo.retirarEstoque(100));

        assertTrue(exception.getMessage().contains("Estoque insuficiente"));
    }

    @Test
    @DisplayName("Deve verificar disponibilidade de estoque corretamente")
    void deveVerificarDisponibilidadeDeEstoqueCorretamente() {
        assertTrue(insumo.temEstoqueDisponivel(10));
        assertTrue(insumo.temEstoqueDisponivel(20));
        assertFalse(insumo.temEstoqueDisponivel(21));
    }

    @Test
    @DisplayName("Deve ter ID após criação")
    void deveTerIdAposCriacao() {
        assertNotNull(insumo.getId());
    }
}
