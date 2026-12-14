package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.CPF;

public class CPFTests {

    @Test
    @DisplayName("Deve criar CPF válido")
    void criarCPFValido() {
        CPF cpf = CPF.criar("52998224725");
        assertNotNull(cpf);
        assertEquals("52998224725", cpf.getValor());
    }

    @Test
    @DisplayName("Deve criar CPF válido com formatação")
    void criarCPFComFormatacao() {
        CPF cpf = CPF.criar("529.982.247-25");
        assertNotNull(cpf);
        assertEquals("52998224725", cpf.getValor());
    }

    @Test
    @DisplayName("Deve normalizar CPF removendo caracteres especiais")
    void normalizarCPF() {
        CPF cpf = CPF.criar("529.982.247-25");
        assertEquals("52998224725", cpf.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar CPF com dígitos inválidos")
    void rejeitarCPFDigitosInvalidos() {
        assertThrows(DomainException.class, () -> CPF.criar("12345678900"));
    }

    @Test
    @DisplayName("Deve rejeitar CPF com todos os dígitos iguais")
    void rejeitarCPFDigitosIguais() {
        assertThrows(DomainException.class, () -> CPF.criar("00000000000"));
        assertThrows(DomainException.class, () -> CPF.criar("11111111111"));
        assertThrows(DomainException.class, () -> CPF.criar("99999999999"));
    }

    @Test
    @DisplayName("Deve rejeitar CPF com menos de 11 dígitos")
    void rejeitarCPFCurto() {
        assertThrows(DomainException.class, () -> CPF.criar("123456789"));
    }

    @Test
    @DisplayName("Deve rejeitar CPF com mais de 11 dígitos")
    void rejeitarCPFLongo() {
        assertThrows(DomainException.class, () -> CPF.criar("123456789012"));
    }

    @Test
    @DisplayName("Deve rejeitar CPF nulo")
    void rejeitarCPFNulo() {
        assertThrows(DomainException.class, () -> CPF.criar(null));
    }

    @Test
    @DisplayName("Deve rejeitar CPF vazio")
    void rejeitarCPFVazio() {
        assertThrows(DomainException.class, () -> CPF.criar(""));
    }

    @Test
    @DisplayName("Deve aceitar outro CPF válido")
    void outroCPFValido() {
        CPF cpf = CPF.criar("11144477735");
        assertNotNull(cpf);
        assertEquals("11144477735", cpf.getValor());
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void cpfImutavel() {
        CPF cpf = CPF.criar("52998224725");
        String valorOriginal = cpf.getValor();
        assertEquals(valorOriginal, cpf.getValor());
    }

    @Test
    @DisplayName("Dois CPFs com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        CPF cpf1 = CPF.criar("52998224725");
        CPF cpf2 = CPF.criar("529.982.247-25");

        assertEquals(cpf1, cpf2);
        assertEquals(cpf1.hashCode(), cpf2.hashCode());
    }

    @Test
    @DisplayName("CPFs diferentes não devem ser iguais")
    void cpfsDiferentes() {
        CPF cpf1 = CPF.criar("52998224725");
        CPF cpf2 = CPF.criar("11144477735");

        assertNotEquals(cpf1, cpf2);
    }

    @Test
    @DisplayName("toString deve retornar o valor do CPF")
    void toStringRetornaValor() {
        CPF cpf = CPF.criar("52998224725");
        assertEquals("52998224725", cpf.toString());
    }
}
