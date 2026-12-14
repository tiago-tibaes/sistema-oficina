package br.com.fiap.techchallenge.sistema_oficina.servicos.api;

import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.dtos.ServicoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.servicos.application.usecases.*;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoException;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.shared.ServicoNotFoundException;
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
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class ServicoControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public CriarServicoUseCase criarServicoUseCase() {
            return Mockito.mock(CriarServicoUseCase.class);
        }

        @Bean
        @Primary
        public BuscarServicoPorIdUseCase buscarServicoPorIdUseCase() {
            return Mockito.mock(BuscarServicoPorIdUseCase.class);
        }

        @Bean
        @Primary
        public ListarServicosUseCase listarServicosUseCase() {
            return Mockito.mock(ListarServicosUseCase.class);
        }

        @Bean
        @Primary
        public AtualizarServicoUseCase atualizarServicoUseCase() {
            return Mockito.mock(AtualizarServicoUseCase.class);
        }

        @Bean
        @Primary
        public DeletarServicoUseCase deletarServicoUseCase() {
            return Mockito.mock(DeletarServicoUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CriarServicoUseCase criarServicoUseCase;

    @Autowired
    private BuscarServicoPorIdUseCase buscarServicoPorIdUseCase;

    @Autowired
    private ListarServicosUseCase listarServicosUseCase;

    @Autowired
    private AtualizarServicoUseCase atualizarServicoUseCase;

    @Autowired
    private DeletarServicoUseCase deletarServicoUseCase;

    @Test
    @DisplayName("POST /api/servicos deve criar serviço com dados válidos")
    void deveCriarServicoComSucesso() throws Exception {
        ServicoRequestDTO request = new ServicoRequestDTO(
            "Troca de Óleo",
            "Troca de óleo do motor com óleo sintético 5W30",
            new BigDecimal("150.00"),
            30,
            "MECANICA"
        );

        ServicoResponseDTO response = new ServicoResponseDTO(
            UUID.randomUUID(),
            "Troca de Óleo",
            "Troca de óleo do motor com óleo sintético 5W30",
            new BigDecimal("150.00"),
            30,
            "MECANICA",
            LocalDateTime.now(),
            null,
            null
        );

        when(criarServicoUseCase.execute(any(ServicoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/servicos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome").value("Troca de Óleo"))
            .andExpect(jsonPath("$.descricao").value("Troca de óleo do motor com óleo sintético 5W30"))
            .andExpect(jsonPath("$.preco").value(150.00))
            .andExpect(jsonPath("$.tempoEstimado").value(30))
            .andExpect(jsonPath("$.categoria").value("MECANICA"))
            .andExpect(jsonPath("$.dtCriacao").exists())
            .andExpect(jsonPath("$.dtExclusao").doesNotExist());
    }

    @Test
    @DisplayName("POST /api/servicos deve retornar 400 com dados inválidos")
    void devRetornar400AoCriarServicoComDadosInvalidos() throws Exception {
        ServicoRequestDTO request = new ServicoRequestDTO(
            "",
            "Descrição",
            new BigDecimal("100.00"),
            30,
            "MECANICA"
        );

        when(criarServicoUseCase.execute(any(ServicoRequestDTO.class)))
            .thenThrow(new ServicoException("Nome do serviço não pode ser vazio"));

        mockMvc.perform(post("/api/servicos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Nome do serviço não pode ser vazio")));
    }

    @Test
    @DisplayName("GET /api/servicos/{id} deve retornar serviço quando existir")
    void deveBuscarServicoPorId() throws Exception {
        UUID id = UUID.randomUUID();
        ServicoResponseDTO response = new ServicoResponseDTO(
            id,
            "Alinhamento",
            "Serviço de alinhamento das 4 rodas",
            new BigDecimal("80.00"),
            60,
            "MECANICA",
            LocalDateTime.now(),
            null,
            null
        );

        when(buscarServicoPorIdUseCase.execute(id)).thenReturn(response);

        mockMvc.perform(get("/api/servicos/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(id.toString()))
            .andExpect(jsonPath("$.nome").value("Alinhamento"))
            .andExpect(jsonPath("$.preco").value(80.00));
    }

    @Test
    @DisplayName("GET /api/servicos/{id} deve retornar 404 quando não existir")
    void deveRetornar400QuandoServicoNaoExistir() throws Exception {
        UUID id = UUID.randomUUID();

        when(buscarServicoPorIdUseCase.execute(id))
            .thenThrow(new ServicoNotFoundException("Serviço não encontrado com id: " + id));

        mockMvc.perform(get("/api/servicos/{id}", id))
            .andExpect(status().isNotFound())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("não encontrado")));
    }

    @Test
    @DisplayName("GET /api/servicos deve retornar lista de serviços")
    void deveListarServicos() throws Exception {
        List<ServicoResponseDTO> servicos = Arrays.asList(
            new ServicoResponseDTO(
                UUID.randomUUID(),
                "Troca de Óleo",
                "Troca de óleo do motor",
                new BigDecimal("150.00"),
                30,
                "MECANICA",
                LocalDateTime.now(),
                null,
                null
            ),
            new ServicoResponseDTO(
                UUID.randomUUID(),
                "Alinhamento",
                "Alinhamento das 4 rodas",
                new BigDecimal("80.00"),
                60,
                "MECANICA",
                LocalDateTime.now(),
                null,
                null
            )
        );

        when(listarServicosUseCase.execute()).thenReturn(servicos);

        mockMvc.perform(get("/api/servicos"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].nome").value("Troca de Óleo"))
            .andExpect(jsonPath("$[1].nome").value("Alinhamento"));
    }

    @Test
    @DisplayName("PUT /api/servicos/{id} deve atualizar serviço")
    void deveAtualizarServico() throws Exception {
        UUID id = UUID.randomUUID();
        ServicoRequestDTO request = new ServicoRequestDTO(
            "Troca de Óleo Premium",
            "Troca de óleo sintético premium",
            new BigDecimal("200.00"),
            45,
            "MECANICA"
        );

        ServicoResponseDTO response = new ServicoResponseDTO(
            id,
            "Troca de Óleo Premium",
            "Troca de óleo sintético premium",
            new BigDecimal("200.00"),
            45,
            "MECANICA",
            LocalDateTime.now().minusDays(1),
            LocalDateTime.now(),
            null
        );

        when(atualizarServicoUseCase.execute(any(UUID.class), any(ServicoRequestDTO.class)))
            .thenReturn(response);

        mockMvc.perform(put("/api/servicos/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome").value("Troca de Óleo Premium"))
            .andExpect(jsonPath("$.preco").value(200.00))
            .andExpect(jsonPath("$.dtAtualizacao").exists());
    }

    @Test
    @DisplayName("DELETE /api/servicos/{id} deve deletar serviço")
    void deveDeletarServico() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/api/servicos/{id}", id))
            .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("POST /api/servicos deve retornar 400 com preço negativo")
    void deveRetornar400ComPrecoNegativo() throws Exception {
        ServicoRequestDTO request = new ServicoRequestDTO(
            "Serviço",
            "Descrição",
            new BigDecimal("-100.00"),
            30,
            "MECANICA"
        );

        when(criarServicoUseCase.execute(any(ServicoRequestDTO.class)))
            .thenThrow(new ServicoException("Preço do serviço não pode ser negativo"));

        mockMvc.perform(post("/api/servicos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Preço do serviço não pode ser negativo")));
    }
}
