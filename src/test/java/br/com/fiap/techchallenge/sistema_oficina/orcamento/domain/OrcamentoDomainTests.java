package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OrcamentoDomainTests {

    @Nested
    @DisplayName("Criação de Orçamento")
    class CriacaoOrcamento {

        @Test
        @DisplayName("Deve criar orçamento com status RASCUNHO")
        void criarOrcamentoComStatusRascunho() {
            UUID ordemServicoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();

            Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);

            assertNotNull(orcamento.getId());
            assertEquals(ordemServicoId, orcamento.getOrdemServicoId());
            assertEquals(clienteId, orcamento.getClienteId());
            assertEquals(StatusOrcamento.RASCUNHO, orcamento.getStatus());
            assertEquals(BigDecimal.ZERO, orcamento.getValorTotal());
            assertTrue(orcamento.getItens().isEmpty());
            assertTrue(orcamento.getAutorizacoes().isEmpty());
            assertNotNull(orcamento.getDtCriacao());
            assertTrue(orcamento.isEditavel());
        }

        @Test
        @DisplayName("Deve lançar exceção para ordemServicoId nulo")
        void rejeitarOrdemServicoIdNulo() {
            UUID clienteId = UUID.randomUUID();
            assertThrows(NullPointerException.class, () -> Orcamento.criar(null, clienteId));
        }

        @Test
        @DisplayName("Deve lançar exceção para clienteId nulo")
        void rejeitarClienteIdNulo() {
            UUID ordemServicoId = UUID.randomUUID();
            assertThrows(NullPointerException.class, () -> Orcamento.criar(ordemServicoId, null));
        }
    }

    @Nested
    @DisplayName("Gerenciamento de Itens")
    class GerenciamentoItens {

        @Test
        @DisplayName("Deve adicionar item ao orçamento")
        void adicionarItemAoOrcamento() {
            Orcamento orcamento = criarOrcamento();

            ItemOrcamento item = orcamento.adicionarItem(
                    "SERVICO",
                    UUID.randomUUID(),
                    "Troca de óleo",
                    1,
                    new BigDecimal("150.00")
            );

            assertNotNull(item);
            assertEquals(1, orcamento.getItens().size());
            assertEquals(new BigDecimal("150.00"), orcamento.getValorTotal());
        }

        @Test
        @DisplayName("Deve recalcular valor total ao adicionar itens")
        void recalcularValorTotal() {
            Orcamento orcamento = criarOrcamento();

            orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));
            orcamento.adicionarItem("PECA", UUID.randomUUID(), "Filtro de óleo", 2, new BigDecimal("50.00"));
            orcamento.adicionarItem("INSUMO", UUID.randomUUID(), "Óleo 5W30", 4, new BigDecimal("25.00"));

            assertEquals(new BigDecimal("350.00"), orcamento.getValorTotal());
        }

        @Test
        @DisplayName("Deve remover item do orçamento")
        void removerItemDoOrcamento() {
            Orcamento orcamento = criarOrcamento();
            ItemOrcamento item = orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));

            orcamento.removerItem(item.getId());

            assertTrue(orcamento.getItens().isEmpty());
            assertEquals(BigDecimal.ZERO, orcamento.getValorTotal());
        }

        @Test
        @DisplayName("Deve lançar exceção ao remover item inexistente")
        void rejeitarRemocaoItemInexistente() {
            Orcamento orcamento = criarOrcamento();
            assertThrows(OrcamentoException.class, () -> orcamento.removerItem(UUID.randomUUID()));
        }

        @Test
        @DisplayName("Não deve permitir adicionar item em orçamento não editável")
        void rejeitarAdicaoItemOrcamentoNaoEditavel() {
            Orcamento orcamento = criarOrcamentoEnviado();

            assertThrows(OrcamentoException.class, () ->
                    orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"))
            );
        }
    }

    @Nested
    @DisplayName("Workflow de Aprovação")
    class WorkflowAprovacao {

        @Test
        @DisplayName("Deve enviar orçamento para aprovação")
        void enviarParaAprovacao() {
            Orcamento orcamento = criarOrcamentoComItens();

            orcamento.enviarParaAprovacao();

            assertEquals(StatusOrcamento.ENVIADO, orcamento.getStatus());
            assertNotNull(orcamento.getValidoAte());
            assertNotNull(orcamento.getDtEnvio());
            assertTrue(orcamento.isAguardandoAprovacao());
            assertFalse(orcamento.isEditavel());
        }

        @Test
        @DisplayName("Deve enviar com validade customizada")
        void enviarComValidadeCustomizada() {
            Orcamento orcamento = criarOrcamentoComItens();

            orcamento.enviarParaAprovacao(30);

            assertEquals(StatusOrcamento.ENVIADO, orcamento.getStatus());
            assertTrue(orcamento.getValidoAte().isAfter(java.time.LocalDateTime.now().plusDays(29)));
        }

        @Test
        @DisplayName("Não deve enviar orçamento sem itens")
        void rejeitarEnvioSemItens() {
            Orcamento orcamento = criarOrcamento();

            assertThrows(OrcamentoException.class, () -> orcamento.enviarParaAprovacao());
        }

        @Test
        @DisplayName("Não deve enviar orçamento que não está em RASCUNHO")
        void rejeitarEnvioOrcamentoNaoRascunho() {
            Orcamento orcamento = criarOrcamentoEnviado();

            assertThrows(OrcamentoException.class, () -> orcamento.enviarParaAprovacao());
        }

        @Test
        @DisplayName("Deve aprovar orçamento")
        void aprovarOrcamento() {
            Orcamento orcamento = criarOrcamentoEnviado();
            UUID clienteId = orcamento.getClienteId();

            Autorizacao autorizacao = orcamento.aprovar(clienteId, "Aprovado conforme combinado");

            assertEquals(StatusOrcamento.APROVADO, orcamento.getStatus());
            assertTrue(orcamento.isAprovado());
            assertNotNull(autorizacao);
            assertTrue(autorizacao.isAprovacao());
            assertEquals(1, orcamento.getAutorizacoes().size());
        }

        @Test
        @DisplayName("Deve rejeitar orçamento")
        void rejeitarOrcamento() {
            Orcamento orcamento = criarOrcamentoEnviado();
            UUID clienteId = orcamento.getClienteId();

            Autorizacao autorizacao = orcamento.rejeitar(clienteId, "Valor acima do esperado");

            assertEquals(StatusOrcamento.REJEITADO, orcamento.getStatus());
            assertTrue(orcamento.isRejeitado());
            assertNotNull(autorizacao);
            assertTrue(autorizacao.isRejeicao());
        }

        @Test
        @DisplayName("Não deve permitir cliente diferente aprovar")
        void rejeitarAprovacaoClienteDiferente() {
            Orcamento orcamento = criarOrcamentoEnviado();
            UUID outroCliente = UUID.randomUUID();

            assertThrows(OrcamentoException.class, () -> orcamento.aprovar(outroCliente, "Aprovado"));
        }

        @Test
        @DisplayName("Deve cancelar orçamento")
        void cancelarOrcamento() {
            Orcamento orcamento = criarOrcamentoComItens();

            orcamento.cancelar();

            assertEquals(StatusOrcamento.CANCELADO, orcamento.getStatus());
            assertTrue(orcamento.isCancelado());
        }

        @Test
        @DisplayName("Não deve cancelar orçamento aprovado")
        void rejeitarCancelamentoOrcamentoAprovado() {
            Orcamento orcamento = criarOrcamentoAprovado();

            assertThrows(OrcamentoException.class, () -> orcamento.cancelar());
        }
    }

    @Nested
    @DisplayName("Item de Orçamento")
    class ItemOrcamentoTests {

        @Test
        @DisplayName("Deve criar item com cálculo de valor total")
        void criarItemComCalculoValorTotal() {
            ItemOrcamento item = ItemOrcamento.criar(
                    UUID.randomUUID(),
                    "PECA",
                    UUID.randomUUID(),
                    "Filtro de óleo",
                    3,
                    new BigDecimal("45.50")
            );

            assertEquals(new BigDecimal("136.50"), item.getValorTotal());
            assertTrue(item.isPeca());
        }

        @Test
        @DisplayName("Deve rejeitar tipo de item inválido")
        void rejeitarTipoItemInvalido() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "INVALIDO", UUID.randomUUID(), "Desc", 1, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar quantidade zero ou negativa")
        void rejeitarQuantidadeInvalida() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), "Desc", 0, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar valor unitário negativo")
        void rejeitarValorUnitarioNegativo() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), "Desc", 1, new BigDecimal("-10"))
            );
        }
    }

    @Nested
    @DisplayName("Autorização")
    class AutorizacaoTests {

        @Test
        @DisplayName("Deve criar aprovação")
        void criarAprovacao() {
            UUID orcamentoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();

            Autorizacao autorizacao = Autorizacao.aprovar(orcamentoId, clienteId, "Aprovado");

            assertNotNull(autorizacao.getId());
            assertEquals(orcamentoId, autorizacao.getOrcamentoId());
            assertEquals(clienteId, autorizacao.getClienteId());
            assertTrue(autorizacao.isAprovacao());
            assertNotNull(autorizacao.getDataAutorizacao());
        }

        @Test
        @DisplayName("Deve criar rejeição")
        void criarRejeicao() {
            UUID orcamentoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();

            Autorizacao autorizacao = Autorizacao.rejeitar(orcamentoId, clienteId, "Muito caro");

            assertTrue(autorizacao.isRejeicao());
            assertEquals("Muito caro", autorizacao.getObservacao());
        }

        @Test
        @DisplayName("Deve exigir motivo para rejeição")
        void exigirMotivoRejeicao() {
            assertThrows(OrcamentoException.class, () ->
                    Autorizacao.rejeitar(UUID.randomUUID(), UUID.randomUUID(), null)
            );
            assertThrows(OrcamentoException.class, () ->
                    Autorizacao.rejeitar(UUID.randomUUID(), UUID.randomUUID(), "   ")
            );
        }
    }

    private Orcamento criarOrcamento() {
        return Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
    }

    private Orcamento criarOrcamentoComItens() {
        Orcamento orcamento = criarOrcamento();
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));
        return orcamento;
    }

    private Orcamento criarOrcamentoEnviado() {
        Orcamento orcamento = criarOrcamentoComItens();
        orcamento.enviarParaAprovacao();
        return orcamento;
    }

    private Orcamento criarOrcamentoAprovado() {
        Orcamento orcamento = criarOrcamentoEnviado();
        orcamento.aprovar(orcamento.getClienteId(), "Aprovado");
        return orcamento;
    }

    @Nested
    @DisplayName("Reconstituição de Entidades")
    class ReconstituicaoEntidades {

        @Test
        @DisplayName("Deve reconstituir orçamento com todos os campos")
        void reconstituirOrcamento() {
            UUID id = UUID.randomUUID();
            UUID ordemServicoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime dtAtualizacao = LocalDateTime.now().minusDays(5);
            LocalDateTime dtEnvio = LocalDateTime.now().minusDays(4);
            LocalDateTime dtResposta = LocalDateTime.now().minusDays(3);
            LocalDateTime validoAte = LocalDateTime.now().plusDays(3);
            BigDecimal valorTotal = new BigDecimal("500.00");

            List<ItemOrcamento> itens = new ArrayList<>();
            itens.add(ItemOrcamento.criar(id, "SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("500.00")));

            List<Autorizacao> autorizacoes = new ArrayList<>();
            autorizacoes.add(Autorizacao.aprovar(id, clienteId, "OK"));

            Orcamento orcamento = Orcamento.reconstituir(
                    id, ordemServicoId, clienteId, StatusOrcamento.APROVADO,
                    valorTotal, validoAte, dtCriacao, dtAtualizacao, dtEnvio, dtResposta,
                    itens, autorizacoes
            );

            assertEquals(id, orcamento.getId());
            assertEquals(ordemServicoId, orcamento.getOrdemServicoId());
            assertEquals(clienteId, orcamento.getClienteId());
            assertEquals(StatusOrcamento.APROVADO, orcamento.getStatus());
            assertEquals(valorTotal, orcamento.getValorTotal());
            assertEquals(validoAte, orcamento.getValidoAte());
            assertEquals(dtCriacao, orcamento.getDtCriacao());
            assertEquals(dtAtualizacao, orcamento.getDtAtualizacao());
            assertEquals(dtEnvio, orcamento.getDtEnvio());
            assertEquals(dtResposta, orcamento.getDtResposta());
            assertEquals(1, orcamento.getItens().size());
            assertEquals(1, orcamento.getAutorizacoes().size());
        }

        @Test
        @DisplayName("Deve reconstituir orçamento com listas nulas")
        void reconstituirOrcamentoComListasNulas() {
            UUID id = UUID.randomUUID();
            UUID ordemServicoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now();

            Orcamento orcamento = Orcamento.reconstituir(
                    id, ordemServicoId, clienteId, StatusOrcamento.RASCUNHO,
                    null, null, dtCriacao, null, null, null,
                    null, null
            );

            assertEquals(BigDecimal.ZERO, orcamento.getValorTotal());
            assertTrue(orcamento.getItens().isEmpty());
            assertTrue(orcamento.getAutorizacoes().isEmpty());
        }

        @Test
        @DisplayName("Deve reconstituir item de orçamento")
        void reconstituirItemOrcamento() {
            UUID id = UUID.randomUUID();
            UUID orcamentoId = UUID.randomUUID();
            UUID itemId = UUID.randomUUID();

            ItemOrcamento item = ItemOrcamento.reconstituir(
                    id, orcamentoId, "PECA", itemId, "Filtro de óleo", 2, new BigDecimal("50.00")
            );

            assertEquals(id, item.getId());
            assertEquals(orcamentoId, item.getOrcamentoId());
            assertEquals("PECA", item.getTipoItem());
            assertEquals(itemId, item.getItemId());
            assertEquals("Filtro de óleo", item.getDescricao());
            assertEquals(2, item.getQuantidade());
            assertEquals(new BigDecimal("50.00"), item.getValorUnitario());
            assertEquals(new BigDecimal("100.00"), item.getValorTotal());
        }

        @Test
        @DisplayName("Deve reconstituir autorização")
        void reconstituirAutorizacao() {
            UUID id = UUID.randomUUID();
            UUID orcamentoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();
            LocalDateTime dataAutorizacao = LocalDateTime.now().minusDays(1);

            Autorizacao autorizacao = Autorizacao.reconstituir(
                    id, orcamentoId, clienteId, Autorizacao.TipoAutorizacao.APROVACAO, "Aprovado", dataAutorizacao
            );

            assertEquals(id, autorizacao.getId());
            assertEquals(orcamentoId, autorizacao.getOrcamentoId());
            assertEquals(clienteId, autorizacao.getClienteId());
            assertEquals(Autorizacao.TipoAutorizacao.APROVACAO, autorizacao.getTipo());
            assertEquals("Aprovado", autorizacao.getObservacao());
            assertEquals(dataAutorizacao, autorizacao.getDataAutorizacao());
        }
    }

    @Nested
    @DisplayName("Status e Verificações")
    class StatusVerificacoes {

        @Test
        @DisplayName("Deve verificar expiração de orçamento enviado")
        void verificarExpiracao() {
            UUID id = UUID.randomUUID();
            UUID ordemServicoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime validoAte = LocalDateTime.now().minusDays(1);

            Orcamento orcamento = Orcamento.reconstituir(
                    id, ordemServicoId, clienteId, StatusOrcamento.ENVIADO,
                    BigDecimal.TEN, validoAte, dtCriacao, null, dtCriacao, null,
                    null, null
            );

            orcamento.verificarExpiracao();

            assertEquals(StatusOrcamento.EXPIRADO, orcamento.getStatus());
            assertTrue(orcamento.isExpirado());
        }

        @Test
        @DisplayName("Não deve expirar orçamento ainda válido")
        void naoExpirarOrcamentoValido() {
            Orcamento orcamento = criarOrcamentoEnviado();

            orcamento.verificarExpiracao();

            assertEquals(StatusOrcamento.ENVIADO, orcamento.getStatus());
            assertFalse(orcamento.isExpirado());
        }

        @Test
        @DisplayName("isFinalizado deve retornar true para status finais")
        void verificarIsFinalizado() {
            Orcamento aprovado = criarOrcamentoAprovado();
            assertTrue(aprovado.isFinalizado());

            Orcamento rejeitado = criarOrcamentoEnviado();
            rejeitado.rejeitar(rejeitado.getClienteId(), "Não aprovado");
            assertTrue(rejeitado.isFinalizado());

            Orcamento cancelado = criarOrcamentoComItens();
            cancelado.cancelar();
            assertTrue(cancelado.isFinalizado());
        }

        @Test
        @DisplayName("isFinalizado deve retornar false para status não finais")
        void verificarIsFinalizadoFalse() {
            Orcamento rascunho = criarOrcamento();
            assertFalse(rascunho.isFinalizado());

            Orcamento enviado = criarOrcamentoEnviado();
            assertFalse(enviado.isFinalizado());
        }

        @Test
        @DisplayName("getUltimaAutorizacao deve retornar vazio quando não há autorizações")
        void getUltimaAutorizacaoVazia() {
            Orcamento orcamento = criarOrcamento();
            assertTrue(orcamento.getUltimaAutorizacao().isEmpty());
        }

        @Test
        @DisplayName("getUltimaAutorizacao deve retornar última autorização")
        void getUltimaAutorizacao() {
            Orcamento orcamento = criarOrcamentoAprovado();
            assertTrue(orcamento.getUltimaAutorizacao().isPresent());
            assertTrue(orcamento.getUltimaAutorizacao().get().isAprovacao());
        }

        @Test
        @DisplayName("Não deve remover item de orçamento não editável")
        void rejeitarRemocaoItemOrcamentoNaoEditavel() {
            Orcamento orcamento = criarOrcamentoEnviado();
            UUID itemId = orcamento.getItens().get(0).getId();

            assertThrows(OrcamentoException.class, () -> orcamento.removerItem(itemId));
        }

        @Test
        @DisplayName("Não deve permitir cliente diferente rejeitar")
        void rejeitarRejeicaoClienteDiferente() {
            Orcamento orcamento = criarOrcamentoEnviado();
            UUID outroCliente = UUID.randomUUID();

            assertThrows(OrcamentoException.class, () -> orcamento.rejeitar(outroCliente, "Não aprovado"));
        }

        @Test
        @DisplayName("Não deve aprovar orçamento que não está enviado")
        void rejeitarAprovacaoOrcamentoNaoEnviado() {
            Orcamento orcamento = criarOrcamentoComItens();

            assertThrows(OrcamentoException.class, () -> orcamento.aprovar(orcamento.getClienteId(), "OK"));
        }

        @Test
        @DisplayName("Não deve aprovar orçamento expirado")
        void rejeitarAprovacaoOrcamentoExpirado() {
            UUID id = UUID.randomUUID();
            UUID ordemServicoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();
            LocalDateTime dtCriacao = LocalDateTime.now().minusDays(10);
            LocalDateTime validoAte = LocalDateTime.now().minusDays(1);

            List<ItemOrcamento> itens = new ArrayList<>();
            itens.add(ItemOrcamento.criar(id, "SERVICO", UUID.randomUUID(), "Serviço", 1, BigDecimal.TEN));

            Orcamento orcamento = Orcamento.reconstituir(
                    id, ordemServicoId, clienteId, StatusOrcamento.ENVIADO,
                    BigDecimal.TEN, validoAte, dtCriacao, null, dtCriacao, null,
                    itens, null
            );

            assertThrows(OrcamentoException.class, () -> orcamento.aprovar(clienteId, "OK"));
        }
    }

    @Nested
    @DisplayName("Validações de ItemOrcamento")
    class ValidacoesItemOrcamento {

        @Test
        @DisplayName("Deve identificar tipo SERVICO")
        void identificarTipoServico() {
            ItemOrcamento item = ItemOrcamento.criar(
                    UUID.randomUUID(), "SERVICO", UUID.randomUUID(), "Troca de óleo", 1, BigDecimal.TEN
            );

            assertTrue(item.isServico());
            assertFalse(item.isPeca());
            assertFalse(item.isInsumo());
        }

        @Test
        @DisplayName("Deve identificar tipo INSUMO")
        void identificarTipoInsumo() {
            ItemOrcamento item = ItemOrcamento.criar(
                    UUID.randomUUID(), "INSUMO", UUID.randomUUID(), "Óleo", 1, BigDecimal.TEN
            );

            assertTrue(item.isInsumo());
            assertFalse(item.isPeca());
            assertFalse(item.isServico());
        }

        @Test
        @DisplayName("Deve rejeitar tipo de item nulo")
        void rejeitarTipoItemNulo() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), null, UUID.randomUUID(), "Desc", 1, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar tipo de item vazio")
        void rejeitarTipoItemVazio() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "  ", UUID.randomUUID(), "Desc", 1, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar descrição nula")
        void rejeitarDescricaoNula() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), null, 1, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar descrição vazia")
        void rejeitarDescricaoVazia() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), "  ", 1, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar quantidade nula")
        void rejeitarQuantidadeNula() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), "Desc", null, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar quantidade negativa")
        void rejeitarQuantidadeNegativa() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), "Desc", -1, BigDecimal.TEN)
            );
        }

        @Test
        @DisplayName("Deve rejeitar valor unitário nulo")
        void rejeitarValorUnitarioNulo() {
            assertThrows(OrcamentoException.class, () ->
                    ItemOrcamento.criar(UUID.randomUUID(), "PECA", UUID.randomUUID(), "Desc", 1, null)
            );
        }
    }

    @Nested
    @DisplayName("Validações de Autorização")
    class ValidacoesAutorizacao {

        @Test
        @DisplayName("TipoAutorizacao deve ter descrição")
        void tipoAutorizacaoDescricao() {
            assertEquals("Aprovação", Autorizacao.TipoAutorizacao.APROVACAO.getDescricao());
            assertEquals("Rejeição", Autorizacao.TipoAutorizacao.REJEICAO.getDescricao());
        }

        @Test
        @DisplayName("Deve reconstituir autorização de rejeição")
        void reconstituirAutorizacaoRejeicao() {
            UUID id = UUID.randomUUID();
            UUID orcamentoId = UUID.randomUUID();
            UUID clienteId = UUID.randomUUID();
            LocalDateTime dataAutorizacao = LocalDateTime.now();

            Autorizacao autorizacao = Autorizacao.reconstituir(
                    id, orcamentoId, clienteId, Autorizacao.TipoAutorizacao.REJEICAO, "Muito caro", dataAutorizacao
            );

            assertTrue(autorizacao.isRejeicao());
            assertFalse(autorizacao.isAprovacao());
        }
    }
}
