package br.com.fiap.techchallenge.sistema_oficina.ordemservico.api;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.dtos.*;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.*;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.shared.OrdemServicoConverter;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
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
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class OrdemServicoControllerIntegrationTestNew {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public CriarOrdemServicoUseCase criarOrdemServicoUseCase() {
            return Mockito.mock(CriarOrdemServicoUseCase.class);
        }

        @Bean
        @Primary
        public AdicionarItemOrdemServicoUseCase adicionarItemUseCase() {
            return Mockito.mock(AdicionarItemOrdemServicoUseCase.class);
        }

        @Bean
        @Primary
        public AtualizarStatusOrdemServicoUseCase atualizarStatusUseCase() {
            return Mockito.mock(AtualizarStatusOrdemServicoUseCase.class);
        }

        @Bean
        @Primary
        public AprovarOrcamentoUseCase aprovarOrcamentoUseCase() {
            return Mockito.mock(AprovarOrcamentoUseCase.class);
        }

        @Bean
        @Primary
        public CalcularTempoMedioExecucaoUseCase calcularTempoMedioUseCase() {
            return Mockito.mock(CalcularTempoMedioExecucaoUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CriarOrdemServicoUseCase criarOrdemServicoUseCase;

    @Autowired
    private AdicionarItemOrdemServicoUseCase adicionarItemUseCase;

    @Autowired
    private AtualizarStatusOrdemServicoUseCase atualizarStatusUseCase;

    @Autowired
    private AprovarOrcamentoUseCase aprovarOrcamentoUseCase;

    @Autowired
    private CalcularTempoMedioExecucaoUseCase calcularTempoMedioUseCase;

    @Test
    @DisplayName("POST /api/ordens-servico deve criar ordem de serviço")
    void deveCriarOrdemServico() throws Exception {
        UUID clienteId = UUID.randomUUID();
        UUID veiculoId = UUID.randomUUID();
        UUID osId = UUID.randomUUID();

        CriarOrdemServicoRequestDTO request = new CriarOrdemServicoRequestDTO(
                clienteId, veiculoId, "Revisão completa",
                List.of(new ItemOrdemServicoRequestDTO("SERVICO", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("100.00")))
        );

        OrdemServicoResponseDTO response = new OrdemServicoResponseDTO(
                osId, clienteId, veiculoId, "Revisão completa", new BigDecimal("100.00"),
                "RECEBIDA", "Recebida",
                List.of(new ItemOrdemServicoResponseDTO(UUID.randomUUID(), osId, "SERVICO", "Serviço", UUID.randomUUID(), "Troca de óleo", 1, new BigDecimal("100.00"), new BigDecimal("100.00"))),
                LocalDateTime.now(), null, null, null, null, null
        );

        when(criarOrdemServicoUseCase.execute(any(CriarOrdemServicoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/ordens-servico")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("RECEBIDA"))
                .andExpect(jsonPath("$.valorTotal").value(100.00))
                .andExpect(jsonPath("$.itens.length()").value(1));
    }

    @Test
    @DisplayName("PUT /api/ordens-servico/{id}/iniciar-diagnostico deve atualizar status")
    void deveIniciarDiagnostico() throws Exception {
        UUID osId = UUID.randomUUID();

        OrdemServicoResponseDTO response = new OrdemServicoResponseDTO(
                osId, UUID.randomUUID(), UUID.randomUUID(), "Serviço", new BigDecimal("100.00"),
                "EM_DIAGNOSTICO", "Em diagnóstico",
                List.of(), LocalDateTime.now(), LocalDateTime.now(), null, null, null, null
        );

        when(atualizarStatusUseCase.iniciarDiagnostico(osId)).thenReturn(response);

        mockMvc.perform(put("/api/ordens-servico/{id}/iniciar-diagnostico", osId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("EM_DIAGNOSTICO"));
    }

    @Test
    @DisplayName("PUT /api/ordens-servico/{id}/aprovar deve aprovar orçamento")
    void deveAprovarOrcamento() throws Exception {
        UUID osId = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();

        OrdemServicoResponseDTO response = new OrdemServicoResponseDTO(
                osId, clienteId, UUID.randomUUID(), "Serviço", new BigDecimal("100.00"),
                "EM_EXECUCAO", "Em execução",
                List.of(), LocalDateTime.now(), LocalDateTime.now(), null, LocalDateTime.now(), null, null
        );

        when(aprovarOrcamentoUseCase.aprovar(osId, clienteId)).thenReturn(response);

        mockMvc.perform(put("/api/ordens-servico/{id}/aprovar", osId)
                        .param("clienteId", clienteId.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("EM_EXECUCAO"));
    }

    @Test
    @DisplayName("GET /api/ordens-servico/metricas/tempo-medio-execucao deve retornar métricas")
    void deveRetornarTempoMedioExecucao() throws Exception {
        TempoMedioExecucaoDTO response = new TempoMedioExecucaoDTO(
                120L, 2L, "2 hora(s)", 10
        );

        when(calcularTempoMedioUseCase.execute()).thenReturn(response);

        mockMvc.perform(get("/api/ordens-servico/metricas/tempo-medio-execucao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tempoMedioMinutos").value(120))
                .andExpect(jsonPath("$.tempoMedioHoras").value(2))
                .andExpect(jsonPath("$.totalOrdensAnalisadas").value(10));
    }

    @Test
    @DisplayName("PUT /api/ordens-servico/{id}/finalizar deve finalizar OS")
    void deveFinalizarOS() throws Exception {
        UUID osId = UUID.randomUUID();

        OrdemServicoResponseDTO response = new OrdemServicoResponseDTO(
                osId, UUID.randomUUID(), UUID.randomUUID(), "Serviço", new BigDecimal("100.00"),
                "FINALIZADA", "Finalizada",
                List.of(), LocalDateTime.now(), LocalDateTime.now(), null,
                LocalDateTime.now().minusHours(2), LocalDateTime.now(), 120L
        );

        when(atualizarStatusUseCase.finalizar(osId)).thenReturn(response);

        mockMvc.perform(put("/api/ordens-servico/{id}/finalizar", osId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FINALIZADA"))
                .andExpect(jsonPath("$.tempoExecucaoMinutos").value(120));
    }
}
