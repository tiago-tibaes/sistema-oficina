package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.valueobjects.CNPJ;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CNPJ Value Object")
public class CNPJTests {

    @Test
    @DisplayName("Deve criar CNPJ válido")
    void deveCriarCNPJValido() {
        CNPJ cnpj = CNPJ.criar("11.222.333/0001-81");
        assertNotNull(cnpj);
        assertEquals("11222333000181", cnpj.getValor());
    }

    @Test
    @DisplayName("Deve criar CNPJ válido sem máscara")
    void deveCriarCNPJValidoSemMascara() {
        CNPJ cnpj = CNPJ.criar("11222333000181");
        assertNotNull(cnpj);
        assertEquals("11222333000181", cnpj.getValor());
    }

    @Test
    @DisplayName("Deve formatar CNPJ corretamente")
    void deveFormatarCNPJCorretamente() {
        CNPJ cnpj = CNPJ.criar("11222333000181");
        assertEquals("11.222.333/0001-81", cnpj.getFormatado());
    }

    @Test
    @DisplayName("Deve lançar exceção para CNPJ nulo")
    void deveLancarExcecaoParaCNPJNulo() {
        assertThrows(DomainException.class, () -> CNPJ.criar(null));
    }

    @Test
    @DisplayName("Deve lançar exceção para CNPJ vazio")
    void deveLancarExcecaoParaCNPJVazio() {
        assertThrows(DomainException.class, () -> CNPJ.criar(""));
    }

    @Test
    @DisplayName("Deve lançar exceção para CNPJ com menos de 14 dígitos")
    void deveLancarExcecaoParaCNPJMenosDigitos() {
        assertThrows(DomainException.class, () -> CNPJ.criar("1122233300018"));
    }

    @Test
    @DisplayName("Deve lançar exceção para CNPJ com mais de 14 dígitos")
    void deveLancarExcecaoParaCNPJMaisDigitos() {
        assertThrows(DomainException.class, () -> CNPJ.criar("112223330001811"));
    }

    @Test
    @DisplayName("Deve lançar exceção para CNPJ com todos dígitos iguais")
    void deveLancarExcecaoParaCNPJDigitosIguais() {
        assertThrows(DomainException.class, () -> CNPJ.criar("00000000000000"));
        assertThrows(DomainException.class, () -> CNPJ.criar("11111111111111"));
        assertThrows(DomainException.class, () -> CNPJ.criar("99999999999999"));
    }

    @Test
    @DisplayName("Deve lançar exceção para CNPJ com dígito verificador inválido")
    void deveLancarExcecaoParaCNPJDigitoInvalido() {
        assertThrows(DomainException.class, () -> CNPJ.criar("11222333000182"));
    }

    @Test
    @DisplayName("Deve retornar nulo para criarOuNulo com valor nulo")
    void deveRetornarNuloParaValorNulo() {
        assertNull(CNPJ.criarOuNulo(null));
    }

    @Test
    @DisplayName("Deve retornar nulo para criarOuNulo com valor vazio")
    void deveRetornarNuloParaValorVazio() {
        assertNull(CNPJ.criarOuNulo(""));
        assertNull(CNPJ.criarOuNulo("   "));
    }

    @Test
    @DisplayName("Deve criar CNPJ para criarOuNulo com valor válido")
    void deveCriarCNPJParaValorValido() {
        CNPJ cnpj = CNPJ.criarOuNulo("11222333000181");
        assertNotNull(cnpj);
    }

    @Test
    @DisplayName("Deve comparar dois CNPJs iguais")
    void deveCompararCNPJsIguais() {
        CNPJ cnpj1 = CNPJ.criar("11222333000181");
        CNPJ cnpj2 = CNPJ.criar("11.222.333/0001-81");
        assertEquals(cnpj1, cnpj2);
        assertEquals(cnpj1.hashCode(), cnpj2.hashCode());
    }

    @Test
    @DisplayName("Deve comparar dois CNPJs diferentes")
    void deveCompararCNPJsDiferentes() {
        CNPJ cnpj1 = CNPJ.criar("11222333000181");
        CNPJ cnpj2 = CNPJ.criar("27865757000102");
        assertNotEquals(cnpj1, cnpj2);
    }
}
