package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Ano Value Object Tests")
class AnoTest {

    @Test
    @DisplayName("Deve criar ano válido atual")
    void deveCriarAnoValidoAtual() {
        int anoAtual = Year.now().getValue();
        Ano ano = Ano.criar(anoAtual);
        assertEquals(anoAtual, ano.getValor());
    }

    @Test
    @DisplayName("Deve criar ano válido do próximo ano (0km)")
    void deveCriarAnoValidoProximoAno() {
        int proximoAno = Year.now().getValue() + 1;
        Ano ano = Ano.criar(proximoAno);
        assertEquals(proximoAno, ano.getValor());
    }

    @Test
    @DisplayName("Deve criar ano válido antigo")
    void deveCriarAnoValidoAntigo() {
        Ano ano = Ano.criar(1990);
        assertEquals(1990, ano.getValor());
    }

    @Test
    @DisplayName("Deve criar ano limite inferior (1900)")
    void deveCriarAnoLimiteInferior() {
        Ano ano = Ano.criar(1900);
        assertEquals(1900, ano.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção para ano nulo")
    void deveLancarExcecaoParaAnoNulo() {
        assertThrows(DomainException.class, () -> Ano.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para ano muito antigo")
    void deveLancarExcecaoParaAnoMuitoAntigo() {
        assertThrows(DomainException.class, () -> Ano.criar(1899));
    }

    @Test
    @DisplayName("Deve lançar exceção para ano muito futuro")
    void deveLancarExcecaoParaAnoMuitoFuturo() {
        int anoMuitoFuturo = Year.now().getValue() + 2;
        assertThrows(DomainException.class, () -> Ano.criar(anoMuitoFuturo));
    }

    @Test
    @DisplayName("Deve ser igual quando valores são iguais")
    void deveSerIgualQuandoValoresSaoIguais() {
        Ano ano1 = Ano.criar(2020);
        Ano ano2 = Ano.criar(2020);
        assertEquals(ano1, ano2);
        assertEquals(ano1.hashCode(), ano2.hashCode());
    }

    @Test
    @DisplayName("Deve ser diferente quando valores são diferentes")
    void deveSerDiferenteQuandoValoresSaoDiferentes() {
        Ano ano1 = Ano.criar(2020);
        Ano ano2 = Ano.criar(2021);
        assertNotEquals(ano1, ano2);
    }

    @Test
    @DisplayName("ToString deve retornar o valor como string")
    void toStringDeveRetornarValorComoString() {
        Ano ano = Ano.criar(2023);
        assertEquals("2023", ano.toString());
    }

    @Test
    @DisplayName("Equals deve retornar false para null")
    void equalsDeveRetornarFalseParaNull() {
        Ano ano = Ano.criar(2020);
        assertNotEquals(null, ano);
    }

    @Test
    @DisplayName("Equals deve retornar false para tipo diferente")
    void equalsDeveRetornarFalseParaTipoDiferente() {
        Ano ano = Ano.criar(2020);
        assertNotEquals(2020, ano);
    }

    @Test
    @DisplayName("Equals deve retornar true para mesmo objeto")
    void equalsDeveRetornarTrueParaMesmoObjeto() {
        Ano ano = Ano.criar(2020);
        assertEquals(ano, ano);
    }
}
