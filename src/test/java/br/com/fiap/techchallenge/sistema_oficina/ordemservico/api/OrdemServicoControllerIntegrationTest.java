package br.com.fiap.techchallenge.sistema_oficina.ordemservico.api;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.BuscarOrdemServicoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.ListarOrdensServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class OrdemServicoControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public ListarOrdensServicoUseCase listarOrdensServicoUseCase() {
            return Mockito.mock(ListarOrdensServicoUseCase.class);
        }

        @Bean
        @Primary
        public BuscarOrdemServicoPorIdUseCase buscarOrdemServicoPorIdUseCase() {
            return Mockito.mock(BuscarOrdemServicoPorIdUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ListarOrdensServicoUseCase listarOrdensServicoUseCase;

    @Autowired
    private BuscarOrdemServicoPorIdUseCase buscarOrdemServicoPorIdUseCase;

    private static final UUID CLIENTE_ID = UUID.randomUUID();
    private static final UUID VEICULO_ID = UUID.randomUUID();

    @Test
    @DisplayName("GET /api/ordens-servico deve retornar lista de ordens de serviço")
    void listarOrdensServico() throws Exception {
        List<OrdemServico> ordens = Arrays.asList(
            OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00")),
            OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Alinhamento", new BigDecimal("80.00"))
        );

        when(listarOrdensServicoUseCase.execute()).thenReturn(ordens);

        mockMvc.perform(get("/api/ordens-servico"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].descricao").value("Troca de óleo"))
            .andExpect(jsonPath("$[0].valorTotal").value(150.00))
            .andExpect(jsonPath("$[0].status").value("RECEBIDA"))
            .andExpect(jsonPath("$[0].statusDescricao").value("Recebida"))
            .andExpect(jsonPath("$[1].descricao").value("Alinhamento"))
            .andExpect(jsonPath("$[1].valorTotal").value(80.00));
    }

    @Test
    @DisplayName("GET /api/ordens-servico deve retornar lista vazia quando não houver OS")
    void listarOrdensServicoVazia() throws Exception {
        when(listarOrdensServicoUseCase.execute()).thenReturn(List.of());

        mockMvc.perform(get("/api/ordens-servico"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @DisplayName("GET /api/ordens-servico/{id} deve retornar ordem de serviço quando existir")
    void buscarOrdemServicoPorId() throws Exception {
        UUID id = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Troca de óleo", new BigDecimal("150.00"));

        when(buscarOrdemServicoPorIdUseCase.execute(id)).thenReturn(os);

        mockMvc.perform(get("/api/ordens-servico/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.descricao").value("Troca de óleo"))
            .andExpect(jsonPath("$.valorTotal").value(150.00))
            .andExpect(jsonPath("$.status").value("RECEBIDA"))
            .andExpect(jsonPath("$.statusDescricao").value("Recebida"))
            .andExpect(jsonPath("$.clienteId").exists())
            .andExpect(jsonPath("$.veiculoId").exists())
            .andExpect(jsonPath("$.dtCriacao").exists());
    }

    @Test
    @DisplayName("GET /api/ordens-servico/{id} deve retornar 400 quando não existir")
    void buscarOrdemServicoInexistente() throws Exception {
        UUID id = UUID.randomUUID();

        when(buscarOrdemServicoPorIdUseCase.execute(id))
            .thenThrow(new DomainException("Ordem de serviço não encontrada"));

        mockMvc.perform(get("/api/ordens-servico/{id}", id))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("não encontrada")));
    }

    @Test
    @DisplayName("GET /api/ordens-servico/{id} deve retornar OS com todos os campos")
    void buscarOrdemServicoComTodosCampos() throws Exception {
        UUID id = UUID.randomUUID();
        OrdemServico os = OrdemServico.criarNova(CLIENTE_ID, VEICULO_ID, "Revisão completa", new BigDecimal("500.00"));
        os.iniciarDiagnostico();

        when(buscarOrdemServicoPorIdUseCase.execute(id)).thenReturn(os);

        mockMvc.perform(get("/api/ordens-servico/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.clienteId").value(CLIENTE_ID.toString()))
            .andExpect(jsonPath("$.veiculoId").value(VEICULO_ID.toString()))
            .andExpect(jsonPath("$.descricao").value("Revisão completa"))
            .andExpect(jsonPath("$.valorTotal").value(500.00))
            .andExpect(jsonPath("$.status").value("EM_DIAGNOSTICO"))
            .andExpect(jsonPath("$.statusDescricao").value("Em diagnóstico"))
            .andExpect(jsonPath("$.dtCriacao").exists())
            .andExpect(jsonPath("$.dtAtualizacao").exists());
    }
}
