package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Insumo Domain Model Tests")
class InsumoTest {

    @Nested
    @DisplayName("Testes de Criação")
    class CriacaoTests {

        @Test
        @DisplayName("Deve criar insumo com todos os dados válidos")
        void deveCriarInsumoComTodosDadosValidos() {
            Insumo insumo = Insumo.criar(
                    "Óleo Motor",
                    "Mobil",
                    2023,
                    "Óleo sintético para motor",
                    "Sintético",
                    "5W30",
                    "MOBIL-5W30",
                    "API SN Plus",
                    24,
                    100
            );

            assertNotNull(insumo.getId());
            assertEquals("Óleo Motor", insumo.getNome().getValor());
            assertEquals("Mobil", insumo.getMarca().getValor());
            assertEquals(2023, insumo.getAno().getValor());
            assertEquals("Óleo sintético para motor", insumo.getDescricao().getValor());
            assertEquals("Sintético", insumo.getTipoBase().getValor());
            assertEquals("5W30", insumo.getViscosidade().getValor());
            assertEquals("MOBIL-5W30", insumo.getCodigo().getValor());
            assertEquals("API SN Plus", insumo.getEspecificacao().getValor());
            assertEquals(24, insumo.getGarantiaPorTempo().getValor());
            assertEquals(100, insumo.getQuantidade().getValor());
            assertNotNull(insumo.getDtCriacao());
            assertNull(insumo.getDtAtualizacao());
            assertNull(insumo.getDtExclusao());
        }

        @Test
        @DisplayName("Deve lançar exceção para nome inválido")
        void deveLancarExcecaoParaNomeInvalido() {
            assertThrows(PecaException.class, () -> Insumo.criar(
                    "",
                    "Mobil",
                    2023,
                    "Descrição",
                    "Sintético",
                    "5W30",
                    "CODIGO",
                    "API SN",
                    12,
                    50
            ));
        }

        @Test
        @DisplayName("Deve lançar exceção para viscosidade inválida")
        void deveLancarExcecaoParaViscosidadeInvalida() {
            assertThrows(PecaException.class, () -> Insumo.criar(
                    "Óleo",
                    "Mobil",
                    2023,
                    "Descrição",
                    "Sintético",
                    "",
                    "CODIGO",
                    "API SN",
                    12,
                    50
            ));
        }
    }

    @Nested
    @DisplayName("Testes de Reconstituição")
    class ReconstituicaoTests {

        @Test
        @DisplayName("Deve reconstituir insumo com dados existentes")
        void deveReconstituirInsumoComDadosExistentes() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime dtAtualizacao = LocalDateTime.now().minusDays(5);

            Insumo insumo = Insumo.reconstituir(
                    id,
                    "Óleo",
                    "Castrol",
                    2022,
                    "Descrição do insumo",
                    "Mineral",
                    "10W40",
                    "CAST-10W40",
                    "API SL",
                    12,
                    200,
                    dtCriacao,
                    dtAtualizacao,
                    null
            );

            assertEquals(id, insumo.getId());
            assertEquals("Óleo", insumo.getNome().getValor());
            assertEquals("Castrol", insumo.getMarca().getValor());
            assertEquals(dtCriacao, insumo.getDtCriacao());
            assertEquals(dtAtualizacao, insumo.getDtAtualizacao());
            assertNull(insumo.getDtExclusao());
        }

        @Test
        @DisplayName("Deve reconstituir insumo excluído")
        void deveReconstituirInsumoExcluido() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime dtExclusao = LocalDateTime.now().minusDays(1);

            Insumo insumo = Insumo.reconstituir(
                    id,
                    "Óleo",
                    "Shell",
                    2023,
                    "Descrição",
                    "Sintético",
                    "0W20",
                    "SHELL-0W20",
                    "API SP",
                    24,
                    50,
                    dtCriacao,
                    null,
                    dtExclusao
            );

            assertNotNull(insumo.getDtExclusao());
            assertEquals(dtExclusao, insumo.getDtExclusao());
        }
    }

    @Nested
    @DisplayName("Testes de Atualização")
    class AtualizacaoTests {

        @Test
        @DisplayName("Deve atualizar dados do insumo")
        void deveAtualizarDadosDoInsumo() {
            Insumo insumo = criarInsumoPadrao();

            insumo.atualizarDados(
                    "Novo Nome",
                    "Nova Marca",
                    2024,
                    "Nova Descrição",
                    "Semi-Sintético",
                    "15W50",
                    "NOVO-CODIGO",
                    "ACEA A3/B4",
                    36,
                    300
            );

            assertEquals("Novo Nome", insumo.getNome().getValor());
            assertEquals("Nova Marca", insumo.getMarca().getValor());
            assertEquals(2024, insumo.getAno().getValor());
            assertEquals("Nova Descrição", insumo.getDescricao().getValor());
            assertEquals("Semi-Sintético", insumo.getTipoBase().getValor());
            assertEquals("15W50", insumo.getViscosidade().getValor());
            assertEquals("NOVO-CODIGO", insumo.getCodigo().getValor());
            assertEquals("ACEA A3/B4", insumo.getEspecificacao().getValor());
            assertEquals(36, insumo.getGarantiaPorTempo().getValor());
            assertEquals(300, insumo.getQuantidade().getValor());
            assertNotNull(insumo.getDtAtualizacao());
        }
    }

    @Nested
    @DisplayName("Testes de Exclusão e Restauração")
    class ExclusaoRestauracaoTests {

        @Test
        @DisplayName("Deve excluir insumo (soft delete)")
        void deveExcluirInsumo() {
            Insumo insumo = criarInsumoPadrao();
            assertNull(insumo.getDtExclusao());

            insumo.excluir();

            assertNotNull(insumo.getDtExclusao());
        }

        @Test
        @DisplayName("Deve restaurar insumo excluído")
        void deveRestaurarInsumoExcluido() {
            Insumo insumo = criarInsumoPadrao();
            insumo.excluir();
            assertNotNull(insumo.getDtExclusao());

            insumo.restaurar();

            assertNull(insumo.getDtExclusao());
        }
    }

    @Nested
    @DisplayName("Testes de Estoque Adicionais")
    class EstoqueTests {

        @Test
        @DisplayName("Deve lançar exceção ao retirar quantidade nula")
        void deveLancarExcecaoAoRetirarQuantidadeNula() {
            Insumo insumo = criarInsumoPadrao();

            InsumoException exception = assertThrows(InsumoException.class,
                    () -> insumo.retirarEstoque(null));

            assertEquals("Quantidade de saída deve ser maior que zero", exception.getMessage());
        }

        @Test
        @DisplayName("Deve lançar exceção ao retirar quantidade zero")
        void deveLancarExcecaoAoRetirarQuantidadeZero() {
            Insumo insumo = criarInsumoPadrao();

            InsumoException exception = assertThrows(InsumoException.class,
                    () -> insumo.retirarEstoque(0));

            assertEquals("Quantidade de saída deve ser maior que zero", exception.getMessage());
        }

        @Test
        @DisplayName("Deve retornar quantidade em estoque")
        void deveRetornarQuantidadeEmEstoque() {
            Insumo insumo = criarInsumoPadrao();

            assertEquals(100, insumo.getQuantidadeEmEstoque());
        }
    }

    private Insumo criarInsumoPadrao() {
        return Insumo.criar(
                "Óleo Motor",
                "Mobil",
                2023,
                "Óleo sintético para motor",
                "Sintético",
                "5W30",
                "MOBIL-5W30",
                "API SN Plus",
                24,
                100
        );
    }
}
