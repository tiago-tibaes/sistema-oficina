package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Placa;

public class PlacaTests {

    @Test
    @DisplayName("Deve criar placa válida no formato antigo")
    void criarPlacaFormatoAntigo() {
        Placa placa = Placa.criar("ABC1234");
        assertNotNull(placa);
        assertEquals("ABC1234", placa.getValor());
    }

    @Test
    @DisplayName("Deve criar placa válida no formato Mercosul")
    void criarPlacaFormatoMercosul() {
        Placa placa1 = Placa.criar("ABC1D23");
        assertEquals("ABC1D23", placa1.getValor());

        Placa placa2 = Placa.criar("XYZ9A87");
        assertEquals("XYZ9A87", placa2.getValor());
    }

    @Test
    @DisplayName("Deve normalizar placa com formatação")
    void normalizarPlacaComFormatacao() {
        Placa placa = Placa.criar("abc-1234");
        assertEquals("ABC1234", placa.getValor());

        Placa placa2 = Placa.criar("xyz 9a87");
        assertEquals("XYZ9A87", placa2.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar placa inválida")
    void rejeitarPlacaInvalida() {
        assertThrows(DomainException.class, () -> Placa.criar("12345678"));
        assertThrows(DomainException.class, () -> Placa.criar("ABCD123"));
        assertThrows(DomainException.class, () -> Placa.criar(""));
        assertThrows(DomainException.class, () -> Placa.criar(null));
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void placaImutavel() {
        Placa placa = Placa.criar("ABC1234");
        String valorOriginal = placa.getValor();

        assertEquals(valorOriginal, placa.getValor());
    }

    @Test
    @DisplayName("Duas placas com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        Placa placa1 = Placa.criar("ABC1234");
        Placa placa2 = Placa.criar("ABC1234");
        Placa placa3 = Placa.criar("abc-1234"); 

        assertEquals(placa1, placa2);
        assertEquals(placa1, placa3);
        assertEquals(placa1.hashCode(), placa2.hashCode());
    }

    @Test
    @DisplayName("Placas diferentes não devem ser iguais")
    void placasDiferentes() {
        Placa placa1 = Placa.criar("ABC1234");
        Placa placa2 = Placa.criar("XYZ9876");

        assertNotEquals(placa1, placa2);
        assertNotEquals(placa1.hashCode(), placa2.hashCode());
    }

    @Test
    @DisplayName("toString deve retornar o valor da placa")
    void toStringRetornaValor() {
        Placa placa = Placa.criar("ABC1234");
        assertEquals("ABC1234", placa.toString());
    }
}
