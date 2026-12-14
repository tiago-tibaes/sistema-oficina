package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Quantidade Value Object Tests")
class QuantidadeTest {

    @Test
    @DisplayName("Deve criar quantidade válida")
    void deveCriarQuantidadeValida() {
        Quantidade qtd = Quantidade.adicionar(10);
        assertEquals(10, qtd.getValor());
    }

    @Test
    @DisplayName("Deve aceitar quantidade zero")
    void deveAceitarQuantidadeZero() {
        Quantidade qtd = Quantidade.adicionar(0);
        assertEquals(0, qtd.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para quantidade nula")
    void deveLancarExcecaoParaQuantidadeNula() {
        assertThrows(PecaException.class, () -> Quantidade.adicionar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para quantidade negativa")
    void deveLancarExcecaoParaQuantidadeNegativa() {
        assertThrows(PecaException.class, () -> Quantidade.adicionar(-1));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Quantidade qtd1 = Quantidade.adicionar(5);
        Quantidade qtd2 = Quantidade.adicionar(5);
        assertEquals(qtd1, qtd2);
        assertEquals(qtd1.hashCode(), qtd2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Quantidade qtd1 = Quantidade.adicionar(5);
        Quantidade qtd2 = Quantidade.adicionar(10);
        assertNotEquals(qtd1, qtd2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor como string")
    void toStringDeveRetornarValorComoString() {
        Quantidade qtd = Quantidade.adicionar(15);
        assertEquals("15", qtd.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Quantidade qtd = Quantidade.adicionar(5);
        assertNotEquals(null, qtd);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Quantidade qtd = Quantidade.adicionar(5);
        assertNotEquals(5, qtd);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Quantidade qtd = Quantidade.adicionar(5);
        assertEquals(qtd, qtd);
    }
}
