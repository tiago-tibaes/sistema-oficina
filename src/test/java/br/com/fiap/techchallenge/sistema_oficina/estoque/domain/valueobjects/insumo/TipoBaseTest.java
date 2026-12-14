package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TipoBase Value Object Tests")
class TipoBaseTest {

    @Test
    @DisplayName("Deve criar tipo base válido")
    void deveCriarTipoBaseValido() {
        TipoBase tipoBase = TipoBase.criar("Sintético");
        assertEquals("Sintético", tipoBase.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim no tipo base")
    void deveFazerTrimNoTipoBase() {
        TipoBase tipoBase = TipoBase.criar("  Mineral  ");
        assertEquals("Mineral", tipoBase.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para tipo base nulo")
    void deveLancarExcecaoParaTipoBaseNulo() {
        assertThrows(PecaException.class, () -> TipoBase.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para tipo base vazio")
    void deveLancarExcecaoParaTipoBaseVazio() {
        assertThrows(PecaException.class, () -> TipoBase.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para tipo base com apenas espaços")
    void deveLancarExcecaoParaTipoBaseComApenasEspacos() {
        assertThrows(PecaException.class, () -> TipoBase.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        TipoBase tipoBase1 = TipoBase.criar("Sintético");
        TipoBase tipoBase2 = TipoBase.criar("Sintético");
        assertEquals(tipoBase1, tipoBase2);
        assertEquals(tipoBase1.hashCode(), tipoBase2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        TipoBase tipoBase1 = TipoBase.criar("Sintético");
        TipoBase tipoBase2 = TipoBase.criar("Mineral");
        assertNotEquals(tipoBase1, tipoBase2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        TipoBase tipoBase = TipoBase.criar("Semi-sintético");
        assertEquals("Semi-sintético", tipoBase.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        TipoBase tipoBase = TipoBase.criar("Teste");
        assertNotEquals(null, tipoBase);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        TipoBase tipoBase = TipoBase.criar("Teste");
        assertNotEquals("Teste", tipoBase);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        TipoBase tipoBase = TipoBase.criar("Teste");
        assertEquals(tipoBase, tipoBase);
    }
}
