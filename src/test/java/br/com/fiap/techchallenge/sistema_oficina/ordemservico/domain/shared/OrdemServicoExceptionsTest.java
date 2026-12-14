package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("OrdemServico Domain Exceptions Tests")
class OrdemServicoExceptionsTest {

    @Nested
    @DisplayName("DomainException Tests")
    class DomainExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            DomainException ex = new DomainException("Erro de domínio");
            assertEquals("Erro de domínio", ex.getMessage());
        }

        @Test
        @DisplayName("Deve herdar de RuntimeException")
        void deveHerdarDeRuntimeException() {
            DomainException ex = new DomainException("Teste");
            assertTrue(ex instanceof RuntimeException);
        }
    }

    @Nested
    @DisplayName("OrdemServicoNotFoundException Tests")
    class OrdemServicoNotFoundExceptionTests {

        @Test
        @DisplayName("Deve criar exceção com mensagem")
        void deveCriarExcecaoComMensagem() {
            OrdemServicoNotFoundException ex = new OrdemServicoNotFoundException("OS não encontrada");
            assertEquals("OS não encontrada", ex.getMessage());
        }

        @Test
        @DisplayName("Deve herdar de DomainException")
        void deveHerdarDeDomainException() {
            OrdemServicoNotFoundException ex = new OrdemServicoNotFoundException("Teste");
            assertTrue(ex instanceof DomainException);
        }
    }
}
