package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Marca Value Object Tests")
class MarcaTest {

    @Test
    @DisplayName("Deve criar marca válida")
    void deveCriarMarcaValida() {
        Marca marca = Marca.criar("Bosch");
        assertEquals("Bosch", marca.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim na marca")
    void deveFazerTrimNaMarca() {
        Marca marca = Marca.criar("  Mann Filter  ");
        assertEquals("Mann Filter", marca.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para marca nula")
    void deveLancarExcecaoParaMarcaNula() {
        assertThrows(PecaException.class, () -> Marca.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para marca vazia")
    void deveLancarExcecaoParaMarcaVazia() {
        assertThrows(PecaException.class, () -> Marca.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para marca com apenas espaços")
    void deveLancarExcecaoParaMarcaComApenasEspacos() {
        assertThrows(PecaException.class, () -> Marca.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Marca marca1 = Marca.criar("Bosch");
        Marca marca2 = Marca.criar("Bosch");
        assertEquals(marca1, marca2);
        assertEquals(marca1.hashCode(), marca2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Marca marca1 = Marca.criar("Bosch");
        Marca marca2 = Marca.criar("NGK");
        assertNotEquals(marca1, marca2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Marca marca = Marca.criar("Denso");
        assertEquals("Denso", marca.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Marca marca = Marca.criar("Teste");
        assertNotEquals(null, marca);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Marca marca = Marca.criar("Teste");
        assertNotEquals("Teste", marca);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Marca marca = Marca.criar("Teste");
        assertEquals(marca, marca);
    }
}
