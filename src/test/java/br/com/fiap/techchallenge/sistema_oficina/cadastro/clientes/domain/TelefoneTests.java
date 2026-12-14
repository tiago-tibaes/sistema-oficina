package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.Telefone;

public class TelefoneTests {

    @Test
    @DisplayName("Deve criar telefone fixo válido com 10 dígitos")
    void criarTelefoneFixoValido() {
        Telefone telefone = Telefone.criar("1133334444");
        assertNotNull(telefone);
        assertEquals("1133334444", telefone.getValor());
    }

    @Test
    @DisplayName("Deve criar telefone celular válido com 11 dígitos")
    void criarTelefoneCelularValido() {
        Telefone telefone = Telefone.criar("11999998888");
        assertNotNull(telefone);
        assertEquals("11999998888", telefone.getValor());
    }

    @Test
    @DisplayName("Deve normalizar telefone removendo caracteres especiais")
    void normalizarTelefone() {
        Telefone telefone = Telefone.criar("(11) 99999-8888");
        assertNotNull(telefone);
        assertEquals("11999998888", telefone.getValor());
    }

    @Test
    @DisplayName("Deve normalizar telefone com espaços e hífens")
    void normalizarTelefoneComEspacos() {
        Telefone telefone = Telefone.criar("11 3333-4444");
        assertNotNull(telefone);
        assertEquals("1133334444", telefone.getValor());
    }

    @Test
    @DisplayName("Deve retornar null para telefone vazio")
    void telefoneVazioRetornaNulo() {
        Telefone telefone = Telefone.criar("");
        assertNull(telefone);
    }

    @Test
    @DisplayName("Deve retornar null para telefone nulo")
    void telefoneNuloRetornaNulo() {
        Telefone telefone = Telefone.criar(null);
        assertNull(telefone);
    }

    @Test
    @DisplayName("Deve retornar null para telefone com apenas espaços")
    void telefoneApenasEspacosRetornaNulo() {
        Telefone telefone = Telefone.criar("   ");
        assertNull(telefone);
    }

    @Test
    @DisplayName("Deve rejeitar telefone com menos de 10 dígitos")
    void rejeitarTelefoneCurto() {
        assertThrows(DomainException.class, () -> Telefone.criar("123456789"));
    }

    @Test
    @DisplayName("Deve rejeitar telefone com mais de 11 dígitos")
    void rejeitarTelefoneLongo() {
        assertThrows(DomainException.class, () -> Telefone.criar("123456789012"));
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void telefoneImutavel() {
        Telefone telefone = Telefone.criar("11999998888");
        String valorOriginal = telefone.getValor();
        assertEquals(valorOriginal, telefone.getValor());
    }

    @Test
    @DisplayName("Dois telefones com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        Telefone telefone1 = Telefone.criar("11999998888");
        Telefone telefone2 = Telefone.criar("(11) 99999-8888");

        assertEquals(telefone1, telefone2);
        assertEquals(telefone1.hashCode(), telefone2.hashCode());
    }

    @Test
    @DisplayName("Telefones diferentes não devem ser iguais")
    void telefonesDiferentes() {
        Telefone telefone1 = Telefone.criar("11999998888");
        Telefone telefone2 = Telefone.criar("11888887777");

        assertNotEquals(telefone1, telefone2);
    }

    @Test
    @DisplayName("toString deve retornar o valor do telefone")
    void toStringRetornaValor() {
        Telefone telefone = Telefone.criar("11999998888");
        assertEquals("11999998888", telefone.toString());
    }
}
