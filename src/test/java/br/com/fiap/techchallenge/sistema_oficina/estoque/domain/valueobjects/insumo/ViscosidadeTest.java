package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Viscosidade Value Object Tests")
class ViscosidadeTest {

    @Test
    @DisplayName("Deve criar viscosidade válida")
    void deveCriarViscosidadeValida() {
        Viscosidade viscosidade = Viscosidade.criar("5W30");
        assertEquals("5W30", viscosidade.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim na viscosidade")
    void deveFazerTrimNaViscosidade() {
        Viscosidade viscosidade = Viscosidade.criar("  10W40  ");
        assertEquals("10W40", viscosidade.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para viscosidade nula")
    void deveLancarExcecaoParaViscosidadeNula() {
        assertThrows(PecaException.class, () -> Viscosidade.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para viscosidade vazia")
    void deveLancarExcecaoParaViscosidadeVazia() {
        assertThrows(PecaException.class, () -> Viscosidade.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para viscosidade com apenas espaços")
    void deveLancarExcecaoParaViscosidadeComApenasEspacos() {
        assertThrows(PecaException.class, () -> Viscosidade.criar("   "));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Viscosidade viscosidade1 = Viscosidade.criar("5W30");
        Viscosidade viscosidade2 = Viscosidade.criar("5W30");
        assertEquals(viscosidade1, viscosidade2);
        assertEquals(viscosidade1.hashCode(), viscosidade2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Viscosidade viscosidade1 = Viscosidade.criar("5W30");
        Viscosidade viscosidade2 = Viscosidade.criar("10W40");
        assertNotEquals(viscosidade1, viscosidade2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor")
    void toStringDeveRetornarValor() {
        Viscosidade viscosidade = Viscosidade.criar("15W50");
        assertEquals("15W50", viscosidade.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Viscosidade viscosidade = Viscosidade.criar("5W30");
        assertNotEquals(null, viscosidade);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Viscosidade viscosidade = Viscosidade.criar("5W30");
        assertNotEquals("5W30", viscosidade);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Viscosidade viscosidade = Viscosidade.criar("5W30");
        assertEquals(viscosidade, viscosidade);
    }
}
