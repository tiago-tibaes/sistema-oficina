package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NomeTest {

    @Test
    @DisplayName("Deve criar nome com valor válido")
    void deveCriarNomeComValorValido() {
        Nome nome = Nome.criar("Troca de Óleo");

        assertNotNull(nome);
        assertEquals("Troca de Óleo", nome.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim do nome")
    void deveFazerTrimDoNome() {
        Nome nome = Nome.criar("  Alinhamento  ");

        assertEquals("Alinhamento", nome.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção quando nome for nulo")
    void deveLancarExcecaoQuandoNomeForNulo() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Nome.criar(null));

        assertEquals("Nome do serviço não pode ser vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando nome for vazio")
    void deveLancarExcecaoQuandoNomeForVazio() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Nome.criar(""));

        assertEquals("Nome do serviço não pode ser vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando nome for apenas espaços")
    void deveLancarExcecaoQuandoNomeForApenasEspacos() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Nome.criar("   "));

        assertEquals("Nome do serviço não pode ser vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando nome tiver mais de 100 caracteres")
    void deveLancarExcecaoQuandoNomeTiverMaisDe100Caracteres() {
        String nomeMuitoLongo = "a".repeat(101);

        ServicoException exception = assertThrows(ServicoException.class,
            () -> Nome.criar(nomeMuitoLongo));

        assertEquals("Nome do serviço não pode ter mais de 100 caracteres", exception.getMessage());
    }

    @Test
    @DisplayName("Deve aceitar nome com exatamente 100 caracteres")
    void deveAceitarNomeComExatamente100Caracteres() {
        String nomeValido = "a".repeat(100);

        Nome nome = Nome.criar(nomeValido);

        assertEquals(100, nome.getValor().length());
    }

    @Test
    @DisplayName("Dois nomes com mesmo valor devem ser iguais")
    void doisNomesComMesmoValorDevemSerIguais() {
        Nome nome1 = Nome.criar("Balanceamento");
        Nome nome2 = Nome.criar("Balanceamento");

        assertEquals(nome1, nome2);
        assertEquals(nome1.hashCode(), nome2.hashCode());
    }

    @Test
    @DisplayName("ToString deve retornar o valor do nome")
    void toStringDeveRetornarOValorDoNome() {
        Nome nome = Nome.criar("Revisão");

        assertEquals("Revisão", nome.toString());
    }
}
