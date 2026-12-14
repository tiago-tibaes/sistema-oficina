package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PrecoTest {

    @Test
    @DisplayName("Deve criar preço com valor válido")
    void deveCriarPrecoComValorValido() {
        Preco preco = Preco.criar(new BigDecimal("150.00"));

        assertNotNull(preco);
        assertEquals(new BigDecimal("150.00"), preco.getValor());
    }

    @Test
    @DisplayName("Deve aceitar preço zero")
    void deveAceitarPrecoZero() {
        Preco preco = Preco.criar(BigDecimal.ZERO);

        assertNotNull(preco);
        assertEquals(BigDecimal.ZERO, preco.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção quando preço for nulo")
    void deveLancarExcecaoQuandoPrecoForNulo() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Preco.criar(null));

        assertEquals("Preço do serviço não pode ser nulo", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando preço for negativo")
    void deveLancarExcecaoQuandoPrecoForNegativo() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Preco.criar(new BigDecimal("-10.00")));

        assertEquals("Preço do serviço não pode ser negativo", exception.getMessage());
    }

    @Test
    @DisplayName("Dois preços com mesmo valor devem ser iguais")
    void doisPrecosComMesmoValorDevemSerIguais() {
        Preco preco1 = Preco.criar(new BigDecimal("100.00"));
        Preco preco2 = Preco.criar(new BigDecimal("100.00"));

        assertEquals(preco1, preco2);
        assertEquals(preco1.hashCode(), preco2.hashCode());
    }

    @Test
    @DisplayName("ToString deve retornar o valor do preço")
    void toStringDeveRetornarOValorDoPreco() {
        Preco preco = Preco.criar(new BigDecimal("250.50"));

        assertEquals("250.50", preco.toString());
    }
}
