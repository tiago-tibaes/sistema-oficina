package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TipoMovimentacao Enum Tests")
class TipoMovimentacaoTest {

    @Test
    @DisplayName("Deve ter valor ENTRADA com descrição correta")
    void deveTerValorEntradaComDescricaoCorreta() {
        assertEquals("Entrada de estoque", TipoMovimentacao.ENTRADA.getDescricao());
    }

    @Test
    @DisplayName("Deve ter valor SAIDA com descrição correta")
    void deveTerValorSaidaComDescricaoCorreta() {
        assertEquals("Saída de estoque", TipoMovimentacao.SAIDA.getDescricao());
    }

    @Test
    @DisplayName("Deve ter exatamente 2 valores")
    void deveTerExatamente2Valores() {
        assertEquals(2, TipoMovimentacao.values().length);
    }

    @Test
    @DisplayName("Deve converter string para enum ENTRADA")
    void deveConverterStringParaEnumEntrada() {
        assertEquals(TipoMovimentacao.ENTRADA, TipoMovimentacao.valueOf("ENTRADA"));
    }

    @Test
    @DisplayName("Deve converter string para enum SAIDA")
    void deveConverterStringParaEnumSaida() {
        assertEquals(TipoMovimentacao.SAIDA, TipoMovimentacao.valueOf("SAIDA"));
    }

    @Test
    @DisplayName("Deve lançar exceção para valor inválido")
    void deveLancarExcecaoParaValorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> TipoMovimentacao.valueOf("INVALIDO"));
    }
}
