package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Ano;

public class AnoTests {

    @Test
    @DisplayName("Deve criar ano válido")
    void criarAnoValido() {
        Ano ano = Ano.criar(2023);
        assertNotNull(ano);
        assertEquals(2023, ano.getValor());
    }

    @Test
    @DisplayName("Deve aceitar ano mínimo (1900)")
    void anoMinimo() {
        Ano ano = Ano.criar(1900);
        assertEquals(1900, ano.getValor());
    }

    @Test
    @DisplayName("Deve aceitar ano atual + 1 para veículos 0km")
    void anoProximoAno() {
        int proximoAno = java.time.Year.now().getValue() + 1;
        Ano ano = Ano.criar(proximoAno);
        assertEquals(proximoAno, ano.getValor());
    }

    @Test
    @DisplayName("Deve rejeitar ano menor que 1900")
    void rejeitarAnoMenor1900() {
        assertThrows(DomainException.class, () -> Ano.criar(1899));
    }

    @Test
    @DisplayName("Deve rejeitar ano futuro (atual + 2)")
    void rejeitarAnoMuitoFuturo() {
        int anoMuitoFuturo = java.time.Year.now().getValue() + 2;
        assertThrows(DomainException.class, () -> Ano.criar(anoMuitoFuturo));
    }

    @Test
    @DisplayName("Deve rejeitar ano nulo")
    void rejeitarAnoNulo() {
        assertThrows(DomainException.class, () -> Ano.criar(null));
    }

    @Test
    @DisplayName("Value Object deve ser imutável")
    void anoImutavel() {
        Ano ano = Ano.criar(2023);
        Integer valorOriginal = ano.getValor();
        assertEquals(valorOriginal, ano.getValor());
    }

    @Test
    @DisplayName("Dois anos com mesmo valor devem ser iguais")
    void igualdadePorValor() {
        Ano ano1 = Ano.criar(2023);
        Ano ano2 = Ano.criar(2023);

        assertEquals(ano1, ano2);
        assertEquals(ano1.hashCode(), ano2.hashCode());
    }

    @Test
    @DisplayName("Anos diferentes não devem ser iguais")
    void anosDiferentes() {
        Ano ano1 = Ano.criar(2023);
        Ano ano2 = Ano.criar(2024);

        assertNotEquals(ano1, ano2);
    }

    @Test
    @DisplayName("toString deve retornar o valor do ano")
    void toStringRetornaValor() {
        Ano ano = Ano.criar(2023);
        assertEquals("2023", ano.toString());
    }
}
