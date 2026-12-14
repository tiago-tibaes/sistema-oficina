package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Marca;

public class MarcaTests {

    @Test
    @DisplayName("Deve criar marca válida")
    void criarMarcaValida() {
        Marca marca = Marca.criar("Toyota");
        assertNotNull(marca);
        assertEquals("Toyota", marca.getValor());
    }

    @Test
    @DisplayName("Deve normalizar marca com espaços extras")
    void normalizarMarca() {
        Marca marca = Marca.criar("  Honda  ");
        assertEquals("Honda", marca.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar marca vazia")
    void rejeitarMarcaVazia() {
        assertThrows(DomainException.class, () -> Marca.criar(""));
        assertThrows(DomainException.class, () -> Marca.criar("   "));
    }

    @Test
    @DisplayName("Deve rejeitar marca nula")
    void rejeitarMarcaNula() {
        assertThrows(DomainException.class, () -> Marca.criar(null));
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void marcaImutavel() {
        Marca marca = Marca.criar("Volkswagen");
        String valorOriginal = marca.getValor();
        assertEquals(valorOriginal, marca.getValor());
    }

    @Test
    @DisplayName("Duas marcas com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        Marca marca1 = Marca.criar("Fiat");
        Marca marca2 = Marca.criar("Fiat");

        assertEquals(marca1, marca2);
        assertEquals(marca1.hashCode(), marca2.hashCode());
    }

    @Test
    @DisplayName("Marcas diferentes não devem ser iguais")
    void marcasDiferentes() {
        Marca marca1 = Marca.criar("Ford");
        Marca marca2 = Marca.criar("Chevrolet");

        assertNotEquals(marca1, marca2);
    }

    @Test
    @DisplayName("toString deve retornar o valor da marca")
    void toStringRetornaValor() {
        Marca marca = Marca.criar("Nissan");
        assertEquals("Nissan", marca.toString());
    }
}
