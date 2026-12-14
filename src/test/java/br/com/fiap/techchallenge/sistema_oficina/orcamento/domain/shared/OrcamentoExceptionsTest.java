package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Orcamento Domain Exceptions Tests")
class OrcamentoExceptionsTest {

    @Nested
    @DisplayName("OrcamentoException Tests")
    class OrcamentoExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            OrcamentoException ex = new OrcamentoException("Erro no orçamento");
            assertEquals("Erro no orçamento", ex.getMessage());
        }

        @Test
        @DisplayName("Deve herdar de RuntimeException")
        void deveHerdarDeRuntimeException() {
            OrcamentoException ex = new OrcamentoException("Teste");
            assertTrue(ex instanceof RuntimeException);
        }
    }

    @Nested
    @DisplayName("OrcamentoNotFoundException Tests")
    class OrcamentoNotFoundExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            OrcamentoNotFoundException ex = new OrcamentoNotFoundException("Orçamento não encontrado");
            assertEquals("Orçamento não encontrado", ex.getMessage());
        }

        @Test
        @DisplayName("Deve criar exceção com UUID")
        void deveCriarExcecaoComUUID() {
            UUID id = UUID.randomUUID();
            OrcamentoNotFoundException ex = new OrcamentoNotFoundException(id);
            assertEquals("Orçamento não encontrado: " + id, ex.getMessage());
        }

        @Test
        @DisplayName("Deve herdar de OrcamentoException")
        void deveHerdarDeOrcamentoException() {
            OrcamentoNotFoundException ex = new OrcamentoNotFoundException("Teste");
            assertTrue(ex instanceof OrcamentoException);
        }
    }
}
