package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ServicoTest {

    @Test
    @DisplayName("Deve criar serviço com dados válidos")
    void deveCriarServicoComDadosValidos() {
        Servico servico = Servico.criar(
            "Troca de Óleo",
            "Troca de óleo do motor com óleo sintético 5W30",
            new BigDecimal("150.00"),
            30,
            "MECANICA"
        );

        assertNotNull(servico);
        assertNotNull(servico.getId());
        assertEquals("Troca de Óleo", servico.getNome().getValor());
        assertEquals("Troca de óleo do motor com óleo sintético 5W30", servico.getDescricao().getValor());
        assertEquals(new BigDecimal("150.00"), servico.getPreco().getValor());
        assertEquals(30, servico.getTempoEstimado().getValor());
        assertEquals("MECANICA", servico.getCategoria().getValor());
        assertNotNull(servico.getDtCriacao());
        assertNull(servico.getDtAtualizacao());
        assertNull(servico.getDtExclusao());
        assertTrue(servico.isAtivo());
    }

    @Test
    @DisplayName("Deve reconstituir serviço a partir da persistência")
    void deveReconstituirServico() {
        UUID id = UUID.randomUUID();
        LocalDateTime dtCriacao = LocalDateTime.now().minusDays(1);
        LocalDateTime dtAtualizacao = LocalDateTime.now();

        Servico servico = Servico.reconstituir(
            id,
            "Alinhamento",
            "Serviço de alinhamento das 4 rodas",
            new BigDecimal("80.00"),
            60,
            "MECANICA",
            dtCriacao,
            dtAtualizacao,
            null
        );

        assertEquals(id, servico.getId());
        assertEquals("Alinhamento", servico.getNome().getValor());
        assertEquals(dtCriacao, servico.getDtCriacao());
        assertEquals(dtAtualizacao, servico.getDtAtualizacao());
        assertNull(servico.getDtExclusao());
    }

    @Test
    @DisplayName("Deve atualizar dados do serviço")
    void deveAtualizarDadosDoServico() {
        Servico servico = Servico.criar(
            "Balanceamento",
            "Balanceamento das rodas",
            new BigDecimal("50.00"),
            30,
            "MECANICA"
        );

        servico.atualizarDados(
            "Balanceamento Completo",
            "Balanceamento das 4 rodas com pesos novos",
            new BigDecimal("70.00"),
            45,
            "SUSPENSAO"
        );

        assertEquals("Balanceamento Completo", servico.getNome().getValor());
        assertEquals("Balanceamento das 4 rodas com pesos novos", servico.getDescricao().getValor());
        assertEquals(new BigDecimal("70.00"), servico.getPreco().getValor());
        assertEquals(45, servico.getTempoEstimado().getValor());
        assertEquals("SUSPENSAO", servico.getCategoria().getValor());
        assertNotNull(servico.getDtAtualizacao());
    }

    @Test
    @DisplayName("Deve excluir serviço (soft delete)")
    void deveExcluirServico() {
        Servico servico = Servico.criar(
            "Revisão",
            "Revisão completa do veículo",
            new BigDecimal("300.00"),
            120,
            "REVISAO"
        );

        assertTrue(servico.isAtivo());

        servico.excluir();

        assertFalse(servico.isAtivo());
        assertNotNull(servico.getDtExclusao());
    }

    @Test
    @DisplayName("Deve restaurar serviço excluído")
    void deveRestaurarServicoExcluido() {
        Servico servico = Servico.criar(
            "Revisão",
            "Revisão completa do veículo",
            new BigDecimal("300.00"),
            120,
            "REVISAO"
        );

        servico.excluir();
        assertFalse(servico.isAtivo());

        servico.restaurar();
        assertTrue(servico.isAtivo());
        assertNull(servico.getDtExclusao());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar serviço com nome inválido")
    void deveLancarExcecaoAoCriarServicoComNomeInvalido() {
        assertThrows(ServicoException.class, () ->
            Servico.criar(
                "",
                "Descrição válida",
                new BigDecimal("100.00"),
                30,
                "MECANICA"
            )
        );
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar serviço com preço negativo")
    void deveLancarExcecaoAoCriarServicoComPrecoNegativo() {
        assertThrows(ServicoException.class, () ->
            Servico.criar(
                "Serviço",
                "Descrição válida",
                new BigDecimal("-100.00"),
                30,
                "MECANICA"
            )
        );
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar serviço com tempo inválido")
    void deveLancarExcecaoAoCriarServicoComTempoInvalido() {
        assertThrows(ServicoException.class, () ->
            Servico.criar(
                "Serviço",
                "Descrição válida",
                new BigDecimal("100.00"),
                0,
                "MECANICA"
            )
        );
    }
}
