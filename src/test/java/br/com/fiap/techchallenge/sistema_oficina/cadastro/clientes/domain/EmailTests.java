package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.Email;

public class EmailTests {

    @Test
    @DisplayName("Deve criar email válido")
    void criarEmailValido() {
        Email email = Email.criar("usuario@exemplo.com");
        assertNotNull(email);
        assertEquals("usuario@exemplo.com", email.getValor());
    }

    @Test
    @DisplayName("Deve aceitar email com domínio complexo")
    void emailDominioComplexo() {
        Email email = Email.criar("user.name+tag@sub.domain.com.br");
        assertNotNull(email);
        assertEquals("user.name+tag@sub.domain.com.br", email.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar email sem @")
    void rejeitarEmailSemArroba() {
        assertThrows(DomainException.class, () -> Email.criar("usuarioexemplo.com"));
    }

    @Test
    @DisplayName("Deve rejeitar email sem domínio")
    void rejeitarEmailSemDominio() {
        assertThrows(DomainException.class, () -> Email.criar("usuario@"));
    }

    @Test
    @DisplayName("Deve rejeitar email sem usuário")
    void rejeitarEmailSemUsuario() {
        assertThrows(DomainException.class, () -> Email.criar("@exemplo.com"));
    }

    @Test
    @DisplayName("Deve rejeitar email nulo")
    void rejeitarEmailNulo() {
        assertThrows(DomainException.class, () -> Email.criar(null));
    }

    @Test
    @DisplayName("Deve rejeitar email vazio")
    void rejeitarEmailVazio() {
        assertThrows(DomainException.class, () -> Email.criar(""));
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void emailImutavel() {
        Email email = Email.criar("teste@exemplo.com");
        String valorOriginal = email.getValor();
        assertEquals(valorOriginal, email.getValor());
    }

    @Test
    @DisplayName("Dois emails com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        Email email1 = Email.criar("user@example.com");
        Email email2 = Email.criar("user@example.com");

        assertEquals(email1, email2);
        assertEquals(email1.hashCode(), email2.hashCode());
    }

    @Test
    @DisplayName("Emails diferentes não devem ser iguais")
    void emailsDiferentes() {
        Email email1 = Email.criar("user1@example.com");
        Email email2 = Email.criar("user2@example.com");

        assertNotEquals(email1, email2);
    }

    @Test
    @DisplayName("toString deve retornar o valor do email")
    void toStringRetornaValor() {
        Email email = Email.criar("test@test.com");
        assertEquals("test@test.com", email.toString());
    }
}
