package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Modelo Value Object Tests")
class ModeloTest {

    @Test
    @DisplayName("Deve criar modelo válido")
    void deveCriarModeloValido() {
        Modelo modelo = Modelo.criar("Civic");
        assertEquals("Civic", modelo.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim no modelo")
    void deveFazerTrimNoModelo() {
        Modelo modelo = Modelo.criar("  Corolla  ");
        assertEquals("Corolla", modelo.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para modelo nulo")
    void deveLancarExcecaoParaModeloNulo() {
        assertThrows(PecaException.class, () -> Modelo.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para modelo vazio")
    void deveLancarExcecaoParaModeloVazio() {
        assertThrows(PecaException.class, () -> Modelo.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para modelo com apenas espaços")
    void deveLancarExcecaoParaModeloComApenasEspacos() {
        assertThrows(PecaException.class, () -> Modelo.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Modelo modelo1 = Modelo.criar("Golf");
        Modelo modelo2 = Modelo.criar("Golf");
        assertEquals(modelo1, modelo2);
        assertEquals(modelo1.hashCode(), modelo2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Modelo modelo1 = Modelo.criar("Golf");
        Modelo modelo2 = Modelo.criar("Polo");
        assertNotEquals(modelo1, modelo2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Modelo modelo = Modelo.criar("Fiesta");
        assertEquals("Fiesta", modelo.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Modelo modelo = Modelo.criar("Teste");
        assertNotEquals(null, modelo);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Modelo modelo = Modelo.criar("Teste");
        assertNotEquals("Teste", modelo);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Modelo modelo = Modelo.criar("Teste");
        assertEquals(modelo, modelo);
    }
}
