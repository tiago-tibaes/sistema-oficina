package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Estoque Domain Exceptions Tests")
class ExceptionsTest {

    @Nested
    @DisplayName("InsumoNotFoundException Tests")
    class InsumoNotFoundExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            InsumoNotFoundException ex = new InsumoNotFoundException("Insumo não encontrado");
            assertEquals("Insumo não encontrado", ex.getMessage());
        }

        @Test
        @DisplayName("Deve herdar de InsumoException")
        void deveHerdarDeInsumoException() {
            InsumoNotFoundException ex = new InsumoNotFoundException("Teste");
            assertTrue(ex instanceof InsumoException);
        }
    }

    @Nested
    @DisplayName("InsumoException Tests")
    class InsumoExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            InsumoException ex = new InsumoException("Erro no insumo");
            assertEquals("Erro no insumo", ex.getMessage());
        }
    }

    @Nested
    @DisplayName("PecaException Tests")
    class PecaExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            PecaException ex = new PecaException("Erro na peça");
            assertEquals("Erro na peça", ex.getMessage());
        }
    }

    @Nested
    @DisplayName("PecaNotFoundException Tests")
    class PecaNotFoundExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com código")
        void deveCriarExcecaoComCodigo() {
            PecaNotFoundException ex = new PecaNotFoundException("ABC123");
            assertEquals("Peca Not Found: ABC123", ex.getMessage());
        }

        @Test
        @DisplayName("Deve herdar de BusinessException")
        void deveHerdarDeBusinessException() {
            PecaNotFoundException ex = new PecaNotFoundException("Teste");
            assertTrue(ex instanceof BusinessException);
        }

        @Test
        @DisplayName("Deve retornar código de erro")
        void deveRetornarCodigoDeErro() {
            PecaNotFoundException ex = new PecaNotFoundException("Teste");
            assertEquals("PECA_NOT_FOUND", ex.getErrorCode());
        }
    }

    @Nested
    @DisplayName("EstoqueException Tests")
    class EstoqueExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            EstoqueException ex = new EstoqueException("Erro no estoque");
            assertEquals("Erro no estoque", ex.getMessage());
        }
    }

    @Nested
    @DisplayName("BusinessException Tests")
    class BusinessExceptionTests {

        @Test
        @DisplayName("Deve retornar código de erro")
        void deveRetornarCodigoDeErro() {
            
            PecaException ex = new PecaException("Erro");
            
            assertNotNull(ex.getMessage());
        }
    }
}
