package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Peca Domain Model Tests")
class PecaTest {

    @Nested
    @DisplayName("Testes de Criação")
    class CriacaoTests {

        @Test
        @DisplayName("Deve criar peça com todos os dados válidos")
        void deveCriarPecaComTodosDadosValidos() {
            Peca peca = Peca.criar(
                    "Filtro de Óleo",
                    "Bosch",
                    "OF-123",
                    2023,
                    10000,
                    12,
                    "Filtros",
                    "Filtro de óleo para motor",
                    "BOSCH-OF123",
                    50
            );

            assertNotNull(peca.getId());
            assertEquals("Filtro de Óleo", peca.getNome().getValor());
            assertEquals("Bosch", peca.getMarca().getValor());
            assertEquals("OF-123", peca.getModelo().getValor());
            assertEquals(2023, peca.getAno().getValor());
            assertEquals(10000, peca.getGarantiaPorKM().getValor());
            assertEquals(12, peca.getGarantiaPorTempo().getValor());
            assertEquals("Filtros", peca.getCategoria().getValor());
            assertEquals("Filtro de óleo para motor", peca.getDescricao().getValor());
            assertEquals("BOSCH-OF123", peca.getCodigo().getValor());
            assertEquals(50, peca.getQuantidade().getValor());
            assertNotNull(peca.getDtCriacao());
            assertNull(peca.getDtAtualizacao());
            assertNull(peca.getDtExclusao());
        }

        @Test
        @DisplayName("Deve lançar exceção para nome inválido")
        void deveLancarExcecaoParaNomeInvalido() {
            assertThrows(PecaException.class, () -> Peca.criar(
                    "",
                    "Bosch",
                    "OF-123",
                    2023,
                    10000,
                    12,
                    "Filtros",
                    "Descrição",
                    "CODIGO",
                    50
            ));
        }

        @Test
        @DisplayName("Deve lançar exceção para marca inválida")
        void deveLancarExcecaoParaMarcaInvalida() {
            assertThrows(PecaException.class, () -> Peca.criar(
                    "Filtro",
                    "",
                    "OF-123",
                    2023,
                    10000,
                    12,
                    "Filtros",
                    "Descrição",
                    "CODIGO",
                    50
            ));
        }
    }

    @Nested
    @DisplayName("Testes de Reconstituição")
    class ReconstituicaoTests {

        @Test
        @DisplayName("Deve reconstituir peça com dados existentes")
        void deveReconstituirPecaComDadosExistentes() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime dtAtualizacao = LocalDateTime.now().minusDays(5);

            Peca peca = Peca.reconstituir(
                    id,
                    "Filtro",
                    "Bosch",
                    "Descrição da peça",
                    "Modelo X",
                    2022,
                    5000,
                    6,
                    "Motor",
                    "CODIGO-001",
                    100,
                    dtCriacao,
                    dtAtualizacao,
                    null
            );

            assertEquals(id, peca.getId());
            assertEquals("Filtro", peca.getNome().getValor());
            assertEquals(dtCriacao, peca.getDtCriacao());
            assertEquals(dtAtualizacao, peca.getDtAtualizacao());
            assertNull(peca.getDtExclusao());
        }

        @Test
        @DisplayName("Deve reconstituir peça excluída")
        void deveReconstituirPecaExcluida() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime dtExclusao = LocalDateTime.now().minusDays(1);

            Peca peca = Peca.reconstituir(
                    id,
                    "Filtro",
                    "Bosch",
                    "Descrição",
                    "Modelo",
                    2022,
                    5000,
                    6,
                    "Categoria",
                    "CODIGO",
                    50,
                    dtCriacao,
                    null,
                    dtExclusao
            );

            assertNotNull(peca.getDtExclusao());
            assertEquals(dtExclusao, peca.getDtExclusao());
        }
    }

    @Nested
    @DisplayName("Testes de Atualização")
    class AtualizacaoTests {

        @Test
        @DisplayName("Deve atualizar dados da peça")
        void deveAtualizarDadosDaPeca() {
            Peca peca = criarPecaPadrao();

            peca.atualizarDados(
                    "Novo Nome",
                    "Nova Marca",
                    "Nova Descrição",
                    "Novo Modelo",
                    2024,
                    20000,
                    24,
                    "Nova Categoria",
                    "NOVO-CODIGO",
                    200
            );

            assertEquals("Novo Nome", peca.getNome().getValor());
            assertEquals("Nova Marca", peca.getMarca().getValor());
            assertEquals("Nova Descrição", peca.getDescricao().getValor());
            assertEquals("Novo Modelo", peca.getModelo().getValor());
            assertEquals(2024, peca.getAno().getValor());
            assertEquals(20000, peca.getGarantiaPorKM().getValor());
            assertEquals(24, peca.getGarantiaPorTempo().getValor());
            assertEquals("Nova Categoria", peca.getCategoria().getValor());
            assertEquals("NOVO-CODIGO", peca.getCodigo().getValor());
            assertEquals(200, peca.getQuantidade().getValor());
            assertNotNull(peca.getDtAtualizacao());
        }
    }

    @Nested
    @DisplayName("Testes de Exclusão e Restauração")
    class ExclusaoRestauracaoTests {

        @Test
        @DisplayName("Deve excluir peça (soft delete)")
        void deveExcluirPeca() {
            Peca peca = criarPecaPadrao();
            assertNull(peca.getDtExclusao());

            peca.excluir();

            assertNotNull(peca.getDtExclusao());
        }

        @Test
        @DisplayName("Deve restaurar peça excluída")
        void deveRestaurarPecaExcluida() {
            Peca peca = criarPecaPadrao();
            peca.excluir();
            assertNotNull(peca.getDtExclusao());

            peca.restaurar();

            assertNull(peca.getDtExclusao());
        }
    }

    @Nested
    @DisplayName("Testes de Getters")
    class GettersTests {

        @Test
        @DisplayName("Deve retornar quantidade em estoque")
        void deveRetornarQuantidadeEmEstoque() {
            Peca peca = criarPecaPadrao();

            assertEquals(50, peca.getQuantidadeEmEstoque());
        }
    }

    private Peca criarPecaPadrao() {
        return Peca.criar(
                "Filtro de Óleo",
                "Bosch",
                "OF-123",
                2023,
                10000,
                12,
                "Filtros",
                "Filtro de óleo para motor",
                "BOSCH-OF123",
                50
        );
    }
}
