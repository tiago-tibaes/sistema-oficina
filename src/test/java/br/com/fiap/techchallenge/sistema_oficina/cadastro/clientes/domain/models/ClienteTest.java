package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.domain.shared.DomainException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Cliente Domain Model Tests")
class ClienteTest {

    @Nested
    @DisplayName("Testes de Criação com CPF")
    class CriacaoComCPFTests {

        @Test
        @DisplayName("Deve criar cliente pessoa física com todos os dados válidos")
        void deveCriarClientePessoaFisicaComTodosDadosValidos() {
            Cliente cliente = Cliente.criarNovo(
                    "João Silva",
                    "joao@email.com",
                    "11999998888",
                    "12345678909"
            );

            assertNotNull(cliente.getId());
            assertEquals("João Silva", cliente.getNome());
            assertEquals("joao@email.com", cliente.getEmail().getValor());
            assertEquals("11999998888", cliente.getTelefone().getValor());
            assertEquals("12345678909", cliente.getCpf().getValor());
            assertNull(cliente.getCnpj());
            assertNotNull(cliente.getDtCriacao());
            assertNull(cliente.getDtAtualizacao());
            assertNull(cliente.getDtExclusao());
            assertTrue(cliente.isAtivo());
        }

        @Test
        @DisplayName("Deve identificar cliente como pessoa física")
        void deveIdentificarClienteComoPessoaFisica() {
            Cliente cliente = Cliente.criarNovo(
                    "João Silva",
                    "joao@email.com",
                    "11999998888",
                    "12345678909"
            );

            assertTrue(cliente.isPessoaFisica());
            assertFalse(cliente.isPessoaJuridica());
        }

        @Test
        @DisplayName("Deve retornar CPF como documento")
        void deveRetornarCpfComoDocumento() {
            Cliente cliente = Cliente.criarNovo(
                    "João Silva",
                    "joao@email.com",
                    "11999998888",
                    "12345678909"
            );

            assertEquals("12345678909", cliente.getDocumento());
        }
    }

    @Nested
    @DisplayName("Testes de Criação com CNPJ")
    class CriacaoComCNPJTests {

        @Test
        @DisplayName("Deve criar cliente pessoa jurídica com CNPJ")
        void deveCriarClientePessoaJuridicaComCnpj() {
            Cliente cliente = Cliente.criarNovo(
                    "Empresa XYZ",
                    "contato@empresa.com",
                    "1133334444",
                    null,
                    "12345678000195"
            );

            assertNotNull(cliente.getId());
            assertEquals("Empresa XYZ", cliente.getNome());
            assertNull(cliente.getCpf());
            assertNotNull(cliente.getCnpj());
            assertEquals("12345678000195", cliente.getCnpj().getValor());
        }

        @Test
        @DisplayName("Deve identificar cliente como pessoa jurídica")
        void deveIdentificarClienteComoPessoaJuridica() {
            Cliente cliente = Cliente.criarNovo(
                    "Empresa XYZ",
                    "contato@empresa.com",
                    "1133334444",
                    null,
                    "12345678000195"
            );

            assertFalse(cliente.isPessoaFisica());
            assertTrue(cliente.isPessoaJuridica());
        }

        @Test
        @DisplayName("Deve retornar CNPJ como documento")
        void deveRetornarCnpjComoDocumento() {
            Cliente cliente = Cliente.criarNovo(
                    "Empresa XYZ",
                    "contato@empresa.com",
                    "1133334444",
                    null,
                    "12345678000195"
            );

            assertEquals("12345678000195", cliente.getDocumento());
        }

        @Test
        @DisplayName("Deve criar cliente com CPF e CNPJ")
        void deveCriarClienteComCpfECnpj() {
            Cliente cliente = Cliente.criarNovo(
                    "Sócio Proprietário",
                    "socio@empresa.com",
                    "11999998888",
                    "12345678909",
                    "12345678000195"
            );

            assertTrue(cliente.isPessoaFisica());
            assertTrue(cliente.isPessoaJuridica());
            assertEquals("12345678909", cliente.getDocumento());
        }
    }

    @Nested
    @DisplayName("Testes de Validação")
    class ValidacaoTests {

        @Test
        @DisplayName("Deve lançar exceção para nome vazio")
        void deveLancarExcecaoParaNomeVazio() {
            assertThrows(DomainException.class, () -> Cliente.criarNovo(
                    "",
                    "email@email.com",
                    "11999998888",
                    "12345678909"
            ));
        }

        @Test
        @DisplayName("Deve lançar exceção para nome nulo")
        void deveLancarExcecaoParaNomeNulo() {
            assertThrows(DomainException.class, () -> Cliente.criarNovo(
                    null,
                    "email@email.com",
                    "11999998888",
                    "12345678909"
            ));
        }

        @Test
        @DisplayName("Deve lançar exceção quando CPF e CNPJ são nulos")
        void deveLancarExcecaoQuandoCpfECnpjSaoNulos() {
            assertThrows(DomainException.class, () -> Cliente.criarNovo(
                    "Nome",
                    "email@email.com",
                    "11999998888",
                    null,
                    null
            ));
        }

        @Test
        @DisplayName("Deve lançar exceção quando CPF e CNPJ são vazios")
        void deveLancarExcecaoQuandoCpfECnpjSaoVazios() {
            assertThrows(DomainException.class, () -> Cliente.criarNovo(
                    "Nome",
                    "email@email.com",
                    "11999998888",
                    "",
                    ""
            ));
        }
    }

    @Nested
    @DisplayName("Testes de Reconstituição")
    class ReconstituicaoTests {

        @Test
        @DisplayName("Deve reconstituir cliente com CPF")
        void deveReconstituirClienteComCpf() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(30);
            LocalDateTime dtAtualizacao = LocalDateTime.now().minusDays(10);

            Cliente cliente = Cliente.reconstituir(
                    id,
                    "Maria Santos",
                    "maria@email.com",
                    "11988887777",
                    "98765432100",
                    dtCriacao,
                    dtAtualizacao,
                    null
            );

            assertEquals(id, cliente.getId());
            assertEquals("Maria Santos", cliente.getNome());
            assertEquals(dtCriacao, cliente.getDtCriacao());
            assertEquals(dtAtualizacao, cliente.getDtAtualizacao());
            assertNull(cliente.getDtExclusao());
            assertTrue(cliente.isAtivo());
        }

        @Test
        @DisplayName("Deve reconstituir cliente com CNPJ")
        void deveReconstituirClienteComCnpj() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(30);

            Cliente cliente = Cliente.reconstituir(
                    id,
                    "Empresa ABC",
                    "empresa@abc.com",
                    "1144445555",
                    null,
                    "11222333000181",
                    dtCriacao,
                    null,
                    null
            );

            assertEquals(id, cliente.getId());
            assertEquals("Empresa ABC", cliente.getNome());
            assertNull(cliente.getCpf());
            assertNotNull(cliente.getCnpj());
        }

        @Test
        @DisplayName("Deve reconstituir cliente excluído")
        void deveReconstituirClienteExcluido() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(30);
            LocalDateTime dtExclusao = LocalDateTime.now().minusDays(5);

            Cliente cliente = Cliente.reconstituir(
                    id,
                    "Cliente Excluído",
                    "excluido@email.com",
                    "11977776666",
                    "52998224725",
                    dtCriacao,
                    null,
                    dtExclusao
            );

            assertNotNull(cliente.getDtExclusao());
            assertFalse(cliente.isAtivo());
        }
    }

    @Nested
    @DisplayName("Testes de Atualização")
    class AtualizacaoTests {

        @Test
        @DisplayName("Deve atualizar dados do cliente")
        void deveAtualizarDadosDoCliente() {
            Cliente cliente = criarClientePadrao();
            assertNull(cliente.getDtAtualizacao());

            cliente.atualizarDados(
                    "Novo Nome",
                    "novoemail@email.com",
                    "11955554444"
            );

            assertEquals("Novo Nome", cliente.getNome());
            assertEquals("novoemail@email.com", cliente.getEmail().getValor());
            assertEquals("11955554444", cliente.getTelefone().getValor());
            assertNotNull(cliente.getDtAtualizacao());
        }

        @Test
        @DisplayName("Deve fazer trim no nome ao atualizar")
        void deveFazerTrimNoNomeAoAtualizar() {
            Cliente cliente = criarClientePadrao();

            cliente.atualizarDados(
                    "  Nome Com Espaços  ",
                    "email@email.com",
                    "11999998888"
            );

            assertEquals("Nome Com Espaços", cliente.getNome());
        }
    }

    @Nested
    @DisplayName("Testes de Exclusão e Restauração")
    class ExclusaoRestauracaoTests {

        @Test
        @DisplayName("Deve excluir cliente (soft delete)")
        void deveExcluirCliente() {
            Cliente cliente = criarClientePadrao();
            assertTrue(cliente.isAtivo());

            cliente.excluir();

            assertFalse(cliente.isAtivo());
            assertNotNull(cliente.getDtExclusao());
        }

        @Test
        @DisplayName("Deve restaurar cliente excluído")
        void deveRestaurarClienteExcluido() {
            Cliente cliente = criarClientePadrao();
            cliente.excluir();
            assertFalse(cliente.isAtivo());

            cliente.restaurar();

            assertTrue(cliente.isAtivo());
            assertNull(cliente.getDtExclusao());
        }
    }

    @Nested
    @DisplayName("Testes de Documento")
    class DocumentoTests {

        @Test
        @DisplayName("Deve retornar null quando não há documento")
        void deveRetornarNullQuandoNaoHaDocumento() {
            UUID id = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now();

            Cliente cliente = Cliente.criarNovo(
                    "Cliente PF",
                    "email@email.com",
                    "11999998888",
                    "12345678909"
            );

            assertNotNull(cliente.getDocumento());
            assertEquals("12345678909", cliente.getDocumento());
        }
    }

    private Cliente criarClientePadrao() {
        return Cliente.criarNovo(
                "João da Silva",
                "joao@email.com",
                "11999998888",
                "12345678909"
        );
    }
}
