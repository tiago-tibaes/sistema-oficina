package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TipoItem Enum Tests")
class TipoItemTest {

    @Test
    @DisplayName("Deve ter valor PECA com descrição correta")
    void deveTerValorPecaComDescricaoCorreta() {
        assertEquals("Peça", TipoItem.PECA.getDescricao());
    }

    @Test
    @DisplayName("Deve ter valor INSUMO com descrição correta")
    void deveTerValorInsumoComDescricaoCorreta() {
        assertEquals("Insumo", TipoItem.INSUMO.getDescricao());
    }

    @Test
    @DisplayName("Deve ter exatamente 2 valores")
    void deveTerExatamente2Valores() {
        assertEquals(2, TipoItem.values().length);
    }

    @Test
    @DisplayName("Deve converter string para enum PECA")
    void deveConverterStringParaEnumPeca() {
        assertEquals(TipoItem.PECA, TipoItem.valueOf("PECA"));
    }

    @Test
    @DisplayName("Deve converter string para enum INSUMO")
    void deveConverterStringParaEnumInsumo() {
        assertEquals(TipoItem.INSUMO, TipoItem.valueOf("INSUMO"));
    }

    @Test
    @DisplayName("Deve lançar exceção para valor inválido")
    void deveLancarExcecaoParaValorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> TipoItem.valueOf("INVALIDO"));
    }
}
