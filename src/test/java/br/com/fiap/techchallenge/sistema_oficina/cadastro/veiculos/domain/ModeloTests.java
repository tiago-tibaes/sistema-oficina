package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Modelo;

public class ModeloTests {

    @Test
    @DisplayName("Deve criar modelo válido")
    void criarModeloValido() {
        Modelo modelo = Modelo.criar("Corolla");
        assertNotNull(modelo);
        assertEquals("Corolla", modelo.getValor());
    }

    @Test
    @DisplayName("Deve normalizar modelo com espaços extras")
    void normalizarModelo() {
        Modelo modelo = Modelo.criar("  Civic  ");
        assertEquals("Civic", modelo.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar modelo vazio")
    void rejeitarModeloVazio() {
        assertThrows(DomainException.class, () -> Modelo.criar(""));
        assertThrows(DomainException.class, () -> Modelo.criar("   "));
    }

    @Test
    @DisplayName("Deve rejeitar modelo nulo")
    void rejeitarModeloNulo() {
        assertThrows(DomainException.class, () -> Modelo.criar(null));
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void modeloImutavel() {
        Modelo modelo = Modelo.criar("Gol");
        String valorOriginal = modelo.getValor();
        assertEquals(valorOriginal, modelo.getValor());
    }

    @Test
    @DisplayName("Dois modelos com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        Modelo modelo1 = Modelo.criar("Uno");
        Modelo modelo2 = Modelo.criar("Uno");

        assertEquals(modelo1, modelo2);
        assertEquals(modelo1.hashCode(), modelo2.hashCode());
    }

    @Test
    @DisplayName("Modelos diferentes não devem ser iguais")
    void modelosDiferentes() {
        Modelo modelo1 = Modelo.criar("Ka");
        Modelo modelo2 = Modelo.criar("Fiesta");

        assertNotEquals(modelo1, modelo2);
    }

    @Test
    @DisplayName("toString deve retornar o valor do modelo")
    void toStringRetornaValor() {
        Modelo modelo = Modelo.criar("Versa");
        assertEquals("Versa", modelo.toString());
    }
}
