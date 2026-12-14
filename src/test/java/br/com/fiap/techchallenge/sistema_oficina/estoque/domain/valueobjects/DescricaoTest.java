package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Descricao Value Object Tests")
class DescricaoTest {

    @Test
    @DisplayName("Deve criar descrição válida")
    void deveCriarDescricaoValida() {
        Descricao descricao = Descricao.criar("Filtro de óleo motor");
        assertEquals("Filtro de óleo motor", descricao.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim na descrição")
    void deveFazerTrimNaDescricao() {
        Descricao descricao = Descricao.criar("  Descrição com espaços  ");
        assertEquals("Descrição com espaços", descricao.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para descrição nula")
    void deveLancarExcecaoParaDescricaoNula() {
        assertThrows(PecaException.class, () -> Descricao.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para descrição vazia")
    void deveLancarExcecaoParaDescricaoVazia() {
        assertThrows(PecaException.class, () -> Descricao.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para descrição com apenas espaços")
    void deveLancarExcecaoParaDescricaoComApenasEspacos() {
        assertThrows(PecaException.class, () -> Descricao.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Descricao descricao1 = Descricao.criar("Peça automotiva");
        Descricao descricao2 = Descricao.criar("Peça automotiva");
        assertEquals(descricao1, descricao2);
        assertEquals(descricao1.hashCode(), descricao2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Descricao descricao1 = Descricao.criar("Descrição A");
        Descricao descricao2 = Descricao.criar("Descrição B");
        assertNotEquals(descricao1, descricao2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Descricao descricao = Descricao.criar("Minha descrição");
        assertEquals("Minha descrição", descricao.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Descricao descricao = Descricao.criar("Teste");
        assertNotEquals(null, descricao);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Descricao descricao = Descricao.criar("Teste");
        assertNotEquals("Teste", descricao);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Descricao descricao = Descricao.criar("Teste");
        assertEquals(descricao, descricao);
    }
}
