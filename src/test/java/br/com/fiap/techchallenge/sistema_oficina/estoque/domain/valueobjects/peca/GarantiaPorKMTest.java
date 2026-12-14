package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GarantiaPorKM Value Object Tests")
class GarantiaPorKMTest {

    @Test
    @DisplayName("Deve criar garantia por KM válida")
    void deveCriarGarantiaPorKMValida() {
        GarantiaPorKM garantia = GarantiaPorKM.adicionar(10000);
        assertEquals(10000, garantia.getValor());
    }

    @Test
    @DisplayName("Deve aceitar garantia zero")
    void deveAceitarGarantiaZero() {
        GarantiaPorKM garantia = GarantiaPorKM.adicionar(0);
        assertEquals(0, garantia.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para garantia nula")
    void deveLancarExcecaoParaGarantiaNula() {
        assertThrows(PecaException.class, () -> GarantiaPorKM.adicionar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para garantia negativa")
    void deveLancarExcecaoParaGarantiaNegativa() {
        assertThrows(PecaException.class, () -> GarantiaPorKM.adicionar(-1));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        GarantiaPorKM garantia1 = GarantiaPorKM.adicionar(50000);
        GarantiaPorKM garantia2 = GarantiaPorKM.adicionar(50000);
        assertEquals(garantia1, garantia2);
        assertEquals(garantia1.hashCode(), garantia2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        GarantiaPorKM garantia1 = GarantiaPorKM.adicionar(10000);
        GarantiaPorKM garantia2 = GarantiaPorKM.adicionar(20000);
        assertNotEquals(garantia1, garantia2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor como string")
    void toStringDeveRetornarValorComoString() {
        GarantiaPorKM garantia = GarantiaPorKM.adicionar(100000);
        assertEquals("100000", garantia.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        GarantiaPorKM garantia = GarantiaPorKM.adicionar(10000);
        assertNotEquals(null, garantia);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        GarantiaPorKM garantia = GarantiaPorKM.adicionar(10000);
        assertNotEquals(10000, garantia);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        GarantiaPorKM garantia = GarantiaPorKM.adicionar(10000);
        assertEquals(garantia, garantia);
    }
}
