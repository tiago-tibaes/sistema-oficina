package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PecaEstoqueTest {

    private Peca peca;

    @BeforeEach
    void setUp() {
        peca = Peca.criar(
                "Pneu",
                "Pirelli",
                "P7",
                2023,
                50000,
                12,
                "PNEUS",
                "Pneu 205/55R16",
                "PIR205-55R16",
                10
        );
    }

    @Test
    @DisplayName("Deve adicionar estoque com sucesso")
    void deveAdicionarEstoqueComSucesso() {
        Integer quantidadeInicial = peca.getQuantidadeEmEstoque();

        peca.adicionarEstoque(5);

        assertEquals(quantidadeInicial + 5, peca.getQuantidadeEmEstoque());
        assertNotNull(peca.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve retirar estoque com sucesso")
    void deveRetirarEstoqueComSucesso() {
        Integer quantidadeInicial = peca.getQuantidadeEmEstoque();

        peca.retirarEstoque(3);

        assertEquals(quantidadeInicial - 3, peca.getQuantidadeEmEstoque());
        assertNotNull(peca.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar quantidade nula")
    void deveLancarExcecaoAoAdicionarQuantidadeNula() {
        PecaException exception = assertThrows(PecaException.class,
                () -> peca.adicionarEstoque(null));

        assertEquals("Quantidade de entrada deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar quantidade zero")
    void deveLancarExcecaoAoAdicionarQuantidadeZero() {
        PecaException exception = assertThrows(PecaException.class,
                () -> peca.adicionarEstoque(0));

        assertEquals("Quantidade de entrada deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao adicionar quantidade negativa")
    void deveLancarExcecaoAoAdicionarQuantidadeNegativa() {
        PecaException exception = assertThrows(PecaException.class,
                () -> peca.adicionarEstoque(-5));

        assertEquals("Quantidade de entrada deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao retirar quantidade nula")
    void deveLancarExcecaoAoRetirarQuantidadeNula() {
        PecaException exception = assertThrows(PecaException.class,
                () -> peca.retirarEstoque(null));

        assertEquals("Quantidade de saída deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao retirar quantidade zero")
    void deveLancarExcecaoAoRetirarQuantidadeZero() {
        PecaException exception = assertThrows(PecaException.class,
                () -> peca.retirarEstoque(0));

        assertEquals("Quantidade de saída deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando estoque insuficiente")
    void deveLancarExcecaoQuandoEstoqueInsuficiente() {
        PecaException exception = assertThrows(PecaException.class,
                () -> peca.retirarEstoque(100));

        assertTrue(exception.getMessage().contains("Estoque insuficiente"));
    }

    @Test
    @DisplayName("Deve verificar disponibilidade de estoque corretamente")
    void deveVerificarDisponibilidadeDeEstoqueCorretamente() {
        assertTrue(peca.temEstoqueDisponivel(5));
        assertTrue(peca.temEstoqueDisponivel(10));
        assertFalse(peca.temEstoqueDisponivel(11));
        assertFalse(peca.temEstoqueDisponivel(100));
    }

    @Test
    @DisplayName("Deve zerar estoque ao retirar quantidade igual ao disponível")
    void deveZerarEstoqueAoRetirarQuantidadeIgualAoDisponivel() {
        peca.retirarEstoque(10);

        assertEquals(0, peca.getQuantidadeEmEstoque());
    }

    @Test
    @DisplayName("Deve ter ID após criação")
    void deveTerIdAposCriacao() {
        assertNotNull(peca.getId());
    }
}
