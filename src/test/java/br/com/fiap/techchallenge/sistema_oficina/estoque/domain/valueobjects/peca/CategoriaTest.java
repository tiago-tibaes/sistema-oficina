package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Categoria Value Object Tests")
class CategoriaTest {

    @Test
    @DisplayName("Deve criar categoria válida")
    void deveCriarCategoriaValida() {
        Categoria categoria = Categoria.criar("Motor");
        assertEquals("Motor", categoria.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim na categoria")
    void deveFazerTrimNaCategoria() {
        Categoria categoria = Categoria.criar("  Suspensão  ");
        assertEquals("Suspensão", categoria.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para categoria nula")
    void deveLancarExcecaoParaCategoriaNula() {
        assertThrows(PecaException.class, () -> Categoria.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para categoria vazia")
    void deveLancarExcecaoParaCategoriaVazia() {
        assertThrows(PecaException.class, () -> Categoria.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para categoria com apenas espaços")
    void deveLancarExcecaoParaCategoriaComApenasEspacos() {
        assertThrows(PecaException.class, () -> Categoria.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Categoria categoria1 = Categoria.criar("Freios");
        Categoria categoria2 = Categoria.criar("Freios");
        assertEquals(categoria1, categoria2);
        assertEquals(categoria1.hashCode(), categoria2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Categoria categoria1 = Categoria.criar("Freios");
        Categoria categoria2 = Categoria.criar("Motor");
        assertNotEquals(categoria1, categoria2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Categoria categoria = Categoria.criar("Elétrica");
        assertEquals("Elétrica", categoria.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Categoria categoria = Categoria.criar("Teste");
        assertNotEquals(null, categoria);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Categoria categoria = Categoria.criar("Teste");
        assertNotEquals("Teste", categoria);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Categoria categoria = Categoria.criar("Teste");
        assertEquals(categoria, categoria);
    }
}
