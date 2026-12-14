package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Especificacao Value Object Tests")
class EspecificacaoTest {

    @Test
    @DisplayName("Deve criar especificação válida")
    void deveCriarEspecificacaoValida() {
        Especificacao especificacao = Especificacao.criar("API SN");
        assertEquals("API SN", especificacao.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim na especificação")
    void deveFazerTrimNaEspecificacao() {
        Especificacao especificacao = Especificacao.criar("  ACEA A3/B4  ");
        assertEquals("ACEA A3/B4", especificacao.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para especificação nula")
    void deveLancarExcecaoParaEspecificacaoNula() {
        assertThrows(PecaException.class, () -> Especificacao.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para especificação vazia")
    void deveLancarExcecaoParaEspecificacaoVazia() {
        assertThrows(PecaException.class, () -> Especificacao.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para especificação com apenas espaços")
    void deveLancarExcecaoParaEspecificacaoComApenasEspacos() {
        assertThrows(PecaException.class, () -> Especificacao.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Especificacao especificacao1 = Especificacao.criar("API SP");
        Especificacao especificacao2 = Especificacao.criar("API SP");
        assertEquals(especificacao1, especificacao2);
        assertEquals(especificacao1.hashCode(), especificacao2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Especificacao especificacao1 = Especificacao.criar("API SN");
        Especificacao especificacao2 = Especificacao.criar("API SP");
        assertNotEquals(especificacao1, especificacao2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Especificacao especificacao = Especificacao.criar("ILSAC GF-6");
        assertEquals("ILSAC GF-6", especificacao.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Especificacao especificacao = Especificacao.criar("Teste");
        assertNotEquals(null, especificacao);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Especificacao especificacao = Especificacao.criar("Teste");
        assertNotEquals("Teste", especificacao);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Especificacao especificacao = Especificacao.criar("Teste");
        assertEquals(especificacao, especificacao);
    }
}
