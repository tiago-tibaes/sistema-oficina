package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoriaTest {

    @Test
    @DisplayName("Deve criar categoria com valor válido")
    void deveCriarCategoriaComValorValido() {
        Categoria categoria = Categoria.criar("MECANICA");

        assertNotNull(categoria);
        assertEquals("MECANICA", categoria.getValor());
    }

    @Test
    @DisplayName("Deve converter categoria para maiúsculas")
    void deveConverterCategoriaParaMaiusculas() {
        Categoria categoria = Categoria.criar("eletrica");

        assertEquals("ELETRICA", categoria.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim e converter para maiúsculas")
    void deveFazerTrimEConverterParaMaiusculas() {
        Categoria categoria = Categoria.criar("  funilaria  ");

        assertEquals("FUNILARIA", categoria.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção quando categoria for nula")
    void deveLancarExcecaoQuandoCategoriaForNula() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Categoria.criar(null));

        assertEquals("Categoria do serviço não pode ser vazia", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando categoria for vazia")
    void deveLancarExcecaoQuandoCategoriaForVazia() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Categoria.criar(""));

        assertEquals("Categoria do serviço não pode ser vazia", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando categoria tiver mais de 50 caracteres")
    void deveLancarExcecaoQuandoCategoriaTiverMaisDe50Caracteres() {
        String categoriaMuitoLonga = "a".repeat(51);

        ServicoException exception = assertThrows(ServicoException.class,
            () -> Categoria.criar(categoriaMuitoLonga));

        assertEquals("Categoria do serviço não pode ter mais de 50 caracteres", exception.getMessage());
    }

    @Test
    @DisplayName("Duas categorias com mesmo valor devem ser iguais")
    void duasCategoriasComMesmoValorDevemSerIguais() {
        Categoria cat1 = Categoria.criar("PINTURA");
        Categoria cat2 = Categoria.criar("pintura");

        assertEquals(cat1, cat2);
        assertEquals(cat1.hashCode(), cat2.hashCode());
    }
}
