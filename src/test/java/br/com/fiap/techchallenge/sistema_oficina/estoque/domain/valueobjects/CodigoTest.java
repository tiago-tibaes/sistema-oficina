package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Codigo Value Object Tests")
class CodigoTest {

    @Test
    @DisplayName("Deve criar código válido")
    void deveCriarCodigoValido() {
        Codigo codigo = Codigo.criar("ABC123");
        assertEquals("ABC123", codigo.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim no código")
    void deveFazerTrimNoCodigo() {
        Codigo codigo = Codigo.criar("  XYZ789  ");
        assertEquals("XYZ789", codigo.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para código nulo")
    void deveLancarExcecaoParaCodigoNulo() {
        assertThrows(PecaException.class, () -> Codigo.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para código vazio")
    void deveLancarExcecaoParaCodigoVazio() {
        assertThrows(PecaException.class, () -> Codigo.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para código com apenas espaços")
    void deveLancarExcecaoParaCodigoComApenasEspacos() {
        assertThrows(PecaException.class, () -> Codigo.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Codigo codigo1 = Codigo.criar("ABC123");
        Codigo codigo2 = Codigo.criar("ABC123");
        assertEquals(codigo1, codigo2);
        assertEquals(codigo1.hashCode(), codigo2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Codigo codigo1 = Codigo.criar("ABC123");
        Codigo codigo2 = Codigo.criar("XYZ789");
        assertNotEquals(codigo1, codigo2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Codigo codigo = Codigo.criar("CODIGO001");
        assertEquals("CODIGO001", codigo.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Codigo codigo = Codigo.criar("Teste");
        assertNotEquals(null, codigo);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Codigo codigo = Codigo.criar("Teste");
        assertNotEquals("Teste", codigo);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Codigo codigo = Codigo.criar("Teste");
        assertEquals(codigo, codigo);
    }
}
