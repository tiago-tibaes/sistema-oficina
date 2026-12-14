package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TempoEstimadoTest {

    @Test
    @DisplayName("Deve criar tempo estimado com valor válido")
    void deveCriarTempoEstimadoComValorValido() {
        TempoEstimado tempo = TempoEstimado.criar(60);

        assertNotNull(tempo);
        assertEquals(60, tempo.getValor());
    }

    @Test
    @DisplayName("Deve aceitar tempo estimado de 1 minuto")
    void deveAceitarTempoEstimadoDeUmMinuto() {
        TempoEstimado tempo = TempoEstimado.criar(1);

        assertEquals(1, tempo.getValor());
    }

    @Test
    @DisplayName("Deve aceitar tempo estimado máximo de 2880 minutos (48h)")
    void deveAceitarTempoEstimadoMaximo() {
        TempoEstimado tempo = TempoEstimado.criar(2880);

        assertEquals(2880, tempo.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tempo for nulo")
    void deveLancarExcecaoQuandoTempoForNulo() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> TempoEstimado.criar(null));

        assertEquals("Tempo estimado do serviço não pode ser nulo", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tempo for zero")
    void deveLancarExcecaoQuandoTempoForZero() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> TempoEstimado.criar(0));

        assertEquals("Tempo estimado do serviço deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tempo for negativo")
    void deveLancarExcecaoQuandoTempoForNegativo() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> TempoEstimado.criar(-30));

        assertEquals("Tempo estimado do serviço deve ser maior que zero", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tempo for maior que 48 horas")
    void deveLancarExcecaoQuandoTempoForMaiorQue48Horas() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> TempoEstimado.criar(2881));

        assertEquals("Tempo estimado do serviço não pode ser maior que 48 horas (2880 minutos)", exception.getMessage());
    }

    @Test
    @DisplayName("Dois tempos com mesmo valor devem ser iguais")
    void doisTemposComMesmoValorDevemSerIguais() {
        TempoEstimado tempo1 = TempoEstimado.criar(120);
        TempoEstimado tempo2 = TempoEstimado.criar(120);

        assertEquals(tempo1, tempo2);
        assertEquals(tempo1.hashCode(), tempo2.hashCode());
    }

    @Test
    @DisplayName("ToString deve retornar valor formatado")
    void toStringDeveRetornarValorFormatado() {
        TempoEstimado tempo = TempoEstimado.criar(90);

        assertEquals("90 minutos", tempo.toString());
    }
}
