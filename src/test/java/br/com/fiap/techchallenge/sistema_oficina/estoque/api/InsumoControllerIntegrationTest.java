package br.com.fiap.techchallenge.sistema_oficina.estoque.api;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.impl.CriarInsumoUseCaseImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class InsumoControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CriarInsumoUseCaseImpl criarInsumoUseCase;

    @DisplayName("POST /api/insumos deve criar insumo com dados válidos")
    @Test
    @WithMockUser(roles = "admin")
    void deveCriarInsumoComSucesso() throws Exception {
        InsumoRequestDTO requestMock = new InsumoRequestDTO(
                "Óleo Motor",
                "Castrol",
                2024,
                "Óleo sintético para motor",
                "SINTETICO",
                "5W30",
                "CASTROL5W30",
                "API SN PLUS",
                12,
                10
        );

        InsumoResponseDTO responseMock = new InsumoResponseDTO(
                UUID.randomUUID(),
                "Óleo Motor",
                "Castrol",
                2024,
                "Óleo sintético para motor",
                "SINTETICO",
                "5W30",
                "CASTROL5W30",
                "API SN PLUS",
                12,
                10,
                LocalDateTime.now(),
                null,
                null
        );

        Mockito.when(criarInsumoUseCase.execute(any(InsumoRequestDTO.class))).thenReturn(responseMock);

        mockMvc.perform(post("/api/insumos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestMock)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Óleo Motor"))
                .andExpect(jsonPath("$.marca").value("Castrol"))
                .andExpect(jsonPath("$.viscosidade").value("5W30"))
                .andExpect(jsonPath("$.dtExclusao").doesNotExist());

        Mockito.verify(criarInsumoUseCase, Mockito.times(1)).execute(any(InsumoRequestDTO.class));
    }
}
