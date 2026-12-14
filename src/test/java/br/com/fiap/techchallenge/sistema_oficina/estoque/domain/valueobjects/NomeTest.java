package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Nome Value Object Tests")
class NomeTest {

    @Test
    @DisplayName("Deve criar nome válido")
    void deveCriarNomeValido() {
        Nome nome = Nome.criar("Filtro de Óleo");
        assertEquals("Filtro de Óleo", nome.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim no nome")
    void deveFazerTrimNoNome() {
        Nome nome = Nome.criar("  Filtro de Ar  ");
        assertEquals("Filtro de Ar", nome.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para nome nulo")
    void deveLancarExcecaoParaNomeNulo() {
        assertThrows(PecaException.class, () -> Nome.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para nome vazio")
    void deveLancarExcecaoParaNomeVazio() {
        assertThrows(PecaException.class, () -> Nome.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para nome com apenas espaços")
    void deveLancarExcecaoParaNomeComApenasEspacos() {
        assertThrows(PecaException.class, () -> Nome.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Nome nome1 = Nome.criar("Filtro");
        Nome nome2 = Nome.criar("Filtro");
        assertEquals(nome1, nome2);
        assertEquals(nome1.hashCode(), nome2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Nome nome1 = Nome.criar("Filtro");
        Nome nome2 = Nome.criar("Óleo");
        assertNotEquals(nome1, nome2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Nome nome = Nome.criar("Peça");
        assertEquals("Peça", nome.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Nome nome = Nome.criar("Teste");
        assertNotEquals(null, nome);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Nome nome = Nome.criar("Teste");
        assertNotEquals("Teste", nome);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Nome nome = Nome.criar("Teste");
        assertEquals(nome, nome);
    }
}
