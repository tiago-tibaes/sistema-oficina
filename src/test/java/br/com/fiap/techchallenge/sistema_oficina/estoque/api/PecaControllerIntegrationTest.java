package br.com.fiap.techchallenge.sistema_oficina.estoque.api;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.impl.CriarPecaUseCaseImpl;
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
public class PecaControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {

    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CriarPecaUseCaseImpl criarPecaUseCase;

    @DisplayName("POST /api/pecas deve criar peca com dados válidos")
    @Test
    @WithMockUser(roles = "admin")
    void deveCriarPecaComSucesso() throws Exception {

        PecaRequestDTO pecaRequestMock =
                new PecaRequestDTO("Pneu",
                        "VW",
                        "Nivus",
                        2021,
                        "Pneus",
                        "Pneu PIRELLI215/45R18 89W CINTURATO P7",
                        "PIRELLI21545R1889W",
                        10,
                        50000,
                        12
                );

        PecaResponseDTO pecaResponseMock =
                new PecaResponseDTO(
                        UUID.randomUUID(),
                        "Pneu",
                        "VW",
                        "Nivus",
                        2021,
                        "Pneus",
                        "PIRELLI215/45R18 89W CINTURATO P7",
                        "PIRELLI21545R1889W",
                        10,
                        50000,
                        12,
                        LocalDateTime.now(),
                        null,
                        null
                );

        Mockito.when( criarPecaUseCase
                .execute(
                        pecaRequestMock
                )
        ).thenReturn(pecaResponseMock);

        mockMvc.perform(post("/api/pecas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pecaRequestMock)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.marca").value("VW"))
                .andExpect(jsonPath("$.modelo").value("Nivus"))
                .andExpect(jsonPath("$.ano").value(2021))
                .andExpect(jsonPath("$.dtExclusao").doesNotExist());

        Mockito.verify(criarPecaUseCase, Mockito.times(1)).execute(any(PecaRequestDTO.class));

    }

}
