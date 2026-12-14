package br.com.fiap.techchallenge.sistema_oficina.orcamento.api;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.dtos.*;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.usecases.*;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoException;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.shared.OrcamentoNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class OrcamentoControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public CriarOrcamentoUseCase criarOrcamentoUseCase() {
            return Mockito.mock(CriarOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public AdicionarItemOrcamentoUseCase adicionarItemOrcamentoUseCase() {
            return Mockito.mock(AdicionarItemOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public RemoverItemOrcamentoUseCase removerItemOrcamentoUseCase() {
            return Mockito.mock(RemoverItemOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public EnviarOrcamentoUseCase enviarOrcamentoUseCase() {
            return Mockito.mock(EnviarOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public AprovarOrcamentoUseCase aprovarOrcamentoUseCase() {
            return Mockito.mock(AprovarOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public RejeitarOrcamentoUseCase rejeitarOrcamentoUseCase() {
            return Mockito.mock(RejeitarOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public CancelarOrcamentoUseCase cancelarOrcamentoUseCase() {
            return Mockito.mock(CancelarOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public ListarOrcamentosUseCase listarOrcamentosUseCase() {
            return Mockito.mock(ListarOrcamentosUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CriarOrcamentoUseCase criarOrcamentoUseCase;

    @Autowired
    private AdicionarItemOrcamentoUseCase adicionarItemOrcamentoUseCase;

    @Autowired
    private RemoverItemOrcamentoUseCase removerItemOrcamentoUseCase;

    @Autowired
    private EnviarOrcamentoUseCase enviarOrcamentoUseCase;

    @Autowired
    private AprovarOrcamentoUseCase aprovarOrcamentoUseCase;

    @Autowired
    private RejeitarOrcamentoUseCase rejeitarOrcamentoUseCase;

    @Autowired
    private CancelarOrcamentoUseCase cancelarOrcamentoUseCase;

    @Autowired
    private ListarOrcamentosUseCase listarOrcamentosUseCase;

    @Test
    @DisplayName("POST /api/orcamentos deve criar orçamento com sucesso")
    void deveCriarOrcamentoComSucesso() throws Exception {
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        OrcamentoRequestDTO request = new OrcamentoRequestDTO(ordemServicoId, clienteId);

        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        when(criarOrcamentoUseCase.execute(eq(ordemServicoId), eq(clienteId))).thenReturn(orcamento);

        mockMvc.perform(post("/api/orcamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.ordemServicoId").value(ordemServicoId.toString()))
                .andExpect(jsonPath("$.clienteId").value(clienteId.toString()))
                .andExpect(jsonPath("$.status").value("RASCUNHO"))
                .andExpect(jsonPath("$.valorTotal").value(0));
    }

    @Test
    @DisplayName("POST /api/orcamentos deve retornar 422 quando já existe orçamento")
    void deveRetornar400QuandoJaExisteOrcamento() throws Exception {
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        OrcamentoRequestDTO request = new OrcamentoRequestDTO(ordemServicoId, clienteId);

        when(criarOrcamentoUseCase.execute(any(), any()))
                .thenThrow(new OrcamentoException("Já existe um orçamento para esta Ordem de Serviço"));

        mockMvc.perform(post("/api/orcamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.error").value("Já existe um orçamento para esta Ordem de Serviço"));
    }

    @Test
    @DisplayName("GET /api/orcamentos/{id} deve retornar orçamento quando existir")
    void deveBuscarOrcamentoPorId() throws Exception {
        UUID id = UUID.randomUUID();
        UUID ordemServicoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(ordemServicoId, clienteId);
        when(listarOrcamentosUseCase.buscarPorId(id)).thenReturn(Optional.of(orcamento));

        mockMvc.perform(get("/api/orcamentos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("RASCUNHO"));
    }

    @Test
    @DisplayName("GET /api/orcamentos/{id} deve retornar 404 quando não existir")
    void deveRetornar404QuandoOrcamentoNaoExistir() throws Exception {
        UUID id = UUID.randomUUID();

        when(listarOrcamentosUseCase.buscarPorId(id)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/orcamentos/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/orcamentos deve listar todos os orçamentos")
    void deveListarTodosOrcamentos() throws Exception {
        UUID ordemServicoId1 = UUID.randomUUID();
        UUID clienteId1 = UUID.randomUUID();
        UUID ordemServicoId2 = UUID.randomUUID();
        UUID clienteId2 = UUID.randomUUID();

        List<Orcamento> orcamentos = List.of(
                Orcamento.criar(ordemServicoId1, clienteId1),
                Orcamento.criar(ordemServicoId2, clienteId2)
        );

        when(listarOrcamentosUseCase.listarTodos()).thenReturn(orcamentos);

        mockMvc.perform(get("/api/orcamentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("POST /api/orcamentos/{id}/itens deve adicionar item ao orçamento")
    void deveAdicionarItemAoOrcamento() throws Exception {
        UUID orcamentoId = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();

        ItemOrcamentoRequestDTO request = new ItemOrcamentoRequestDTO(
                "SERVICO",
                itemId,
                "Troca de óleo",
                1,
                new BigDecimal("150.00")
        );

        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        orcamento.adicionarItem("SERVICO", itemId, "Troca de óleo", 1, new BigDecimal("150.00"));

        when(adicionarItemOrcamentoUseCase.execute(
                eq(orcamentoId), eq("SERVICO"), eq(itemId), eq("Troca de óleo"), eq(1), any(BigDecimal.class)
        )).thenReturn(orcamento);

        mockMvc.perform(post("/api/orcamentos/{id}/itens", orcamentoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itens.length()").value(1))
                .andExpect(jsonPath("$.valorTotal").value(150.00));
    }

    @Test
    @DisplayName("DELETE /api/orcamentos/{id}/itens/{itemId} deve remover item do orçamento")
    void deveRemoverItemDoOrcamento() throws Exception {
        UUID orcamentoId = UUID.randomUUID();
        UUID itemId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        when(removerItemOrcamentoUseCase.execute(eq(orcamentoId), eq(itemId))).thenReturn(orcamento);

        mockMvc.perform(delete("/api/orcamentos/{id}/itens/{itemId}", orcamentoId, itemId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itens.length()").value(0));
    }

    @Test
    @DisplayName("POST /api/orcamentos/{id}/enviar deve enviar orçamento para aprovação")
    void deveEnviarOrcamentoParaAprovacao() throws Exception {
        UUID orcamentoId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));
        orcamento.enviarParaAprovacao(7);

        when(enviarOrcamentoUseCase.execute(eq(orcamentoId), any())).thenReturn(orcamento);

        mockMvc.perform(post("/api/orcamentos/{id}/enviar", orcamentoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ENVIADO"))
                .andExpect(jsonPath("$.validoAte").exists());
    }

    @Test
    @DisplayName("POST /api/orcamentos/{id}/enviar deve retornar 422 quando orçamento sem itens")
    void deveRetornar400QuandoEnviarOrcamentoSemItens() throws Exception {
        UUID orcamentoId = UUID.randomUUID();

        when(enviarOrcamentoUseCase.execute(eq(orcamentoId), any()))
                .thenThrow(new OrcamentoException("Orçamento deve ter pelo menos um item para ser enviado"));

        mockMvc.perform(post("/api/orcamentos/{id}/enviar", orcamentoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.error").value("Orçamento deve ter pelo menos um item para ser enviado"));
    }

    @Test
    @DisplayName("POST /api/orcamentos/{id}/aprovar deve aprovar orçamento")
    void deveAprovarOrcamento() throws Exception {
        UUID orcamentoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        AutorizacaoRequestDTO request = new AutorizacaoRequestDTO(clienteId, "Aprovado conforme combinado");

        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), clienteId);
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));
        orcamento.enviarParaAprovacao();
        orcamento.aprovar(clienteId, "Aprovado conforme combinado");

        when(aprovarOrcamentoUseCase.execute(eq(orcamentoId), eq(clienteId), any())).thenReturn(orcamento);

        mockMvc.perform(post("/api/orcamentos/{id}/aprovar", orcamentoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("APROVADO"))
                .andExpect(jsonPath("$.autorizacoes.length()").value(1));
    }

    @Test
    @DisplayName("POST /api/orcamentos/{id}/rejeitar deve rejeitar orçamento")
    void deveRejeitarOrcamento() throws Exception {
        UUID orcamentoId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        AutorizacaoRequestDTO request = new AutorizacaoRequestDTO(clienteId, "Valor acima do esperado");

        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), clienteId);
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));
        orcamento.enviarParaAprovacao();
        orcamento.rejeitar(clienteId, "Valor acima do esperado");

        when(rejeitarOrcamentoUseCase.execute(eq(orcamentoId), eq(clienteId), any())).thenReturn(orcamento);

        mockMvc.perform(post("/api/orcamentos/{id}/rejeitar", orcamentoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("REJEITADO"));
    }

    @Test
    @DisplayName("POST /api/orcamentos/{id}/cancelar deve cancelar orçamento")
    void deveCancelarOrcamento() throws Exception {
        UUID orcamentoId = UUID.randomUUID();

        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        orcamento.cancelar();

        when(cancelarOrcamentoUseCase.execute(eq(orcamentoId))).thenReturn(orcamento);

        mockMvc.perform(post("/api/orcamentos/{id}/cancelar", orcamentoId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELADO"));
    }

    @Test
    @DisplayName("GET /api/orcamentos/aguardando-aprovacao deve retornar orçamentos aguardando aprovação")
    void deveListarOrcamentosAguardandoAprovacao() throws Exception {
        Orcamento orcamento = Orcamento.criar(UUID.randomUUID(), UUID.randomUUID());
        orcamento.adicionarItem("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("150.00"));
        orcamento.enviarParaAprovacao();

        when(listarOrcamentosUseCase.buscarAguardandoAprovacao()).thenReturn(List.of(orcamento));

        mockMvc.perform(get("/api/orcamentos/aguardando-aprovacao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].status").value("ENVIADO"));
    }

    @Test
    @DisplayName("GET /api/orcamentos/cliente/{clienteId} deve retornar orçamentos do cliente")
    void deveBuscarOrcamentosPorCliente() throws Exception {
        UUID clienteId = UUID.randomUUID();

        List<Orcamento> orcamentos = List.of(
                Orcamento.criar(UUID.randomUUID(), clienteId),
                Orcamento.criar(UUID.randomUUID(), clienteId)
        );

        when(listarOrcamentosUseCase.buscarPorClienteId(clienteId)).thenReturn(orcamentos);

        mockMvc.perform(get("/api/orcamentos/cliente/{clienteId}", clienteId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
