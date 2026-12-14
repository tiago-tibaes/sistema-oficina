package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GarantiaPorTempo Value Object Tests")
class GarantiaPorTempoTest {

    @Test
    @DisplayName("Deve criar garantia por tempo válida")
    void deveCriarGarantiaPorTempoValida() {
        GarantiaPorTempo garantia = GarantiaPorTempo.adicionar(12);
        assertEquals(12, garantia.getValor());
    }

    @Test
    @DisplayName("Deve aceitar garantia zero")
    void deveAceitarGarantiaZero() {
        GarantiaPorTempo garantia = GarantiaPorTempo.adicionar(0);
        assertEquals(0, garantia.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para garantia nula")
    void deveLancarExcecaoParaGarantiaNula() {
        assertThrows(PecaException.class, () -> GarantiaPorTempo.adicionar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para garantia negativa")
    void deveLancarExcecaoParaGarantiaNegativa() {
        assertThrows(PecaException.class, () -> GarantiaPorTempo.adicionar(-1));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        GarantiaPorTempo garantia1 = GarantiaPorTempo.adicionar(24);
        GarantiaPorTempo garantia2 = GarantiaPorTempo.adicionar(24);
        assertEquals(garantia1, garantia2);
        assertEquals(garantia1.hashCode(), garantia2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        GarantiaPorTempo garantia1 = GarantiaPorTempo.adicionar(12);
        GarantiaPorTempo garantia2 = GarantiaPorTempo.adicionar(24);
        assertNotEquals(garantia1, garantia2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor como string")
    void toStringDeveRetornarValorComoString() {
        GarantiaPorTempo garantia = GarantiaPorTempo.adicionar(36);
        assertEquals("36", garantia.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        GarantiaPorTempo garantia = GarantiaPorTempo.adicionar(12);
        assertNotEquals(null, garantia);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        GarantiaPorTempo garantia = GarantiaPorTempo.adicionar(12);
        assertNotEquals(12, garantia);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        GarantiaPorTempo garantia = GarantiaPorTempo.adicionar(12);
        assertEquals(garantia, garantia);
    }
}
