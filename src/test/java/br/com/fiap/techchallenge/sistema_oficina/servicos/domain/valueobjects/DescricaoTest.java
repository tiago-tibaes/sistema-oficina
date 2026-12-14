package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DescricaoTest {

    @Test
    @DisplayName("Deve criar descrição com valor válido")
    void deveCriarDescricaoComValorValido() {
        Descricao descricao = Descricao.criar("Troca de óleo do motor com óleo sintético");

        assertNotNull(descricao);
        assertEquals("Troca de óleo do motor com óleo sintético", descricao.getValor());
    }

    @Test
    @DisplayName("Deve fazer trim da descrição")
    void deveFazerTrimDaDescricao() {
        Descricao descricao = Descricao.criar("  Serviço de alinhamento  ");

        assertEquals("Serviço de alinhamento", descricao.getValor());
    }

    @Test
    @DisplayName("Deve lançar exceção quando descrição for nula")
    void deveLancarExcecaoQuandoDescricaoForNula() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Descricao.criar(null));

        assertEquals("Descrição do serviço não pode ser vazia", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando descrição for vazia")
    void deveLancarExcecaoQuandoDescricaoForVazia() {
        ServicoException exception = assertThrows(ServicoException.class,
            () -> Descricao.criar(""));

        assertEquals("Descrição do serviço não pode ser vazia", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando descrição tiver mais de 500 caracteres")
    void deveLancarExcecaoQuandoDescricaoTiverMaisDe500Caracteres() {
        String descricaoMuitoLonga = "a".repeat(501);

        ServicoException exception = assertThrows(ServicoException.class,
            () -> Descricao.criar(descricaoMuitoLonga));

        assertEquals("Descrição do serviço não pode ter mais de 500 caracteres", exception.getMessage());
    }

    @Test
    @DisplayName("Deve aceitar descrição com exatamente 500 caracteres")
    void deveAceitarDescricaoComExatamente500Caracteres() {
        String descricaoValida = "a".repeat(500);

        Descricao descricao = Descricao.criar(descricaoValida);

        assertEquals(500, descricao.getValor().length());
    }

    @Test
    @DisplayName("Duas descrições com mesmo valor devem ser iguais")
    void duasDescricoesComMesmoValorDevemSerIguais() {
        Descricao desc1 = Descricao.criar("Serviço completo");
        Descricao desc2 = Descricao.criar("Serviço completo");

        assertEquals(desc1, desc2);
        assertEquals(desc1.hashCode(), desc2.hashCode());
    }
}
