package br.com.fiap.techchallenge.sistema_oficina.estoque.api.movimentacao;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.*;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.EstoqueException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoMovimentacao;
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
public class EstoqueControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public RegistrarEntradaPecaUseCase registrarEntradaPecaUseCase() {
            return Mockito.mock(RegistrarEntradaPecaUseCase.class);
        }

        @Bean
        @Primary
        public RegistrarSaidaPecaUseCase registrarSaidaPecaUseCase() {
            return Mockito.mock(RegistrarSaidaPecaUseCase.class);
        }

        @Bean
        @Primary
        public RegistrarEntradaInsumoUseCase registrarEntradaInsumoUseCase() {
            return Mockito.mock(RegistrarEntradaInsumoUseCase.class);
        }

        @Bean
        @Primary
        public RegistrarSaidaInsumoUseCase registrarSaidaInsumoUseCase() {
            return Mockito.mock(RegistrarSaidaInsumoUseCase.class);
        }

        @Bean
        @Primary
        public ListarMovimentacoesUseCase listarMovimentacoesUseCase() {
            return Mockito.mock(ListarMovimentacoesUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RegistrarEntradaPecaUseCase registrarEntradaPeca;

    @Autowired
    private RegistrarSaidaPecaUseCase registrarSaidaPeca;

    @Autowired
    private RegistrarEntradaInsumoUseCase registrarEntradaInsumo;

    @Autowired
    private RegistrarSaidaInsumoUseCase registrarSaidaInsumo;

    @Autowired
    private ListarMovimentacoesUseCase listarMovimentacoes;

    @Test
    @DisplayName("POST /api/estoque/pecas/entrada deve registrar entrada de estoque de peça")
    void deveRegistrarEntradaPeca() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 10, "Compra de peças"
        );

        MovimentacaoEstoqueResponseDTO response = new MovimentacaoEstoqueResponseDTO(
                UUID.randomUUID(),
                itemId,
                TipoItem.PECA,
                TipoMovimentacao.ENTRADA,
                10,
                5,
                15,
                "Compra de peças",
                LocalDateTime.now()
        );

        when(registrarEntradaPeca.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/estoque/pecas/entrada")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipoItem").value("PECA"))
                .andExpect(jsonPath("$.tipoMovimentacao").value("ENTRADA"))
                .andExpect(jsonPath("$.quantidade").value(10))
                .andExpect(jsonPath("$.quantidadeAnterior").value(5))
                .andExpect(jsonPath("$.quantidadeAtual").value(15));
    }

    @Test
    @DisplayName("POST /api/estoque/pecas/saida deve registrar saída de estoque de peça")
    void deveRegistrarSaidaPeca() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 3, "Uso em OS #123"
        );

        MovimentacaoEstoqueResponseDTO response = new MovimentacaoEstoqueResponseDTO(
                UUID.randomUUID(),
                itemId,
                TipoItem.PECA,
                TipoMovimentacao.SAIDA,
                3,
                10,
                7,
                "Uso em OS #123",
                LocalDateTime.now()
        );

        when(registrarSaidaPeca.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/estoque/pecas/saida")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipoMovimentacao").value("SAIDA"))
                .andExpect(jsonPath("$.quantidade").value(3))
                .andExpect(jsonPath("$.quantidadeAtual").value(7));
    }

    @Test
    @DisplayName("POST /api/estoque/pecas/saida deve retornar 400 quando estoque insuficiente")
    void deveRetornar400QuandoEstoqueInsuficiente() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 100, "Tentativa de saída"
        );

        when(registrarSaidaPeca.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenThrow(new EstoqueException("Estoque insuficiente para saída. Disponível: 10"));

        mockMvc.perform(post("/api/estoque/pecas/saida")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Estoque insuficiente")));
    }

    @Test
    @DisplayName("POST /api/estoque/insumos/entrada deve registrar entrada de estoque de insumo")
    void deveRegistrarEntradaInsumo() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 20, "Compra de óleo"
        );

        MovimentacaoEstoqueResponseDTO response = new MovimentacaoEstoqueResponseDTO(
                UUID.randomUUID(),
                itemId,
                TipoItem.INSUMO,
                TipoMovimentacao.ENTRADA,
                20,
                10,
                30,
                "Compra de óleo",
                LocalDateTime.now()
        );

        when(registrarEntradaInsumo.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/estoque/insumos/entrada")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipoItem").value("INSUMO"))
                .andExpect(jsonPath("$.tipoMovimentacao").value("ENTRADA"))
                .andExpect(jsonPath("$.quantidadeAtual").value(30));
    }

    @Test
    @DisplayName("GET /api/estoque/pecas/{id}/movimentacoes deve listar movimentações de peça")
    void deveListarMovimentacoesPeca() throws Exception {
        UUID itemId = UUID.randomUUID();
        List<MovimentacaoEstoqueResponseDTO> movimentacoes = Arrays.asList(
                new MovimentacaoEstoqueResponseDTO(
                        UUID.randomUUID(), itemId, TipoItem.PECA, TipoMovimentacao.ENTRADA,
                        10, 0, 10, "Compra inicial", LocalDateTime.now()
                ),
                new MovimentacaoEstoqueResponseDTO(
                        UUID.randomUUID(), itemId, TipoItem.PECA, TipoMovimentacao.SAIDA,
                        2, 10, 8, "Uso em OS", LocalDateTime.now()
                )
        );

        when(listarMovimentacoes.executePorItem(itemId, TipoItem.PECA))
                .thenReturn(movimentacoes);

        mockMvc.perform(get("/api/estoque/pecas/{id}/movimentacoes", itemId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].tipoMovimentacao").value("ENTRADA"))
                .andExpect(jsonPath("$[1].tipoMovimentacao").value("SAIDA"));
    }

    @Test
    @DisplayName("GET /api/estoque/movimentacoes deve listar todas movimentações")
    void deveListarTodasMovimentacoes() throws Exception {
        List<MovimentacaoEstoqueResponseDTO> movimentacoes = Arrays.asList(
                new MovimentacaoEstoqueResponseDTO(
                        UUID.randomUUID(), UUID.randomUUID(), TipoItem.PECA, TipoMovimentacao.ENTRADA,
                        10, 0, 10, "Compra", LocalDateTime.now()
                ),
                new MovimentacaoEstoqueResponseDTO(
                        UUID.randomUUID(), UUID.randomUUID(), TipoItem.INSUMO, TipoMovimentacao.ENTRADA,
                        20, 0, 20, "Compra", LocalDateTime.now()
                )
        );

        when(listarMovimentacoes.executeTodas()).thenReturn(movimentacoes);

        mockMvc.perform(get("/api/estoque/movimentacoes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("POST /api/estoque/pecas/entrada deve retornar 404 quando peça não existe")
    void deveRetornar400QuandoPecaNaoExiste() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 10, "Compra"
        );

        when(registrarEntradaPeca.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenThrow(new PecaNotFoundException("Peça não encontrada com id: " + itemId));

        mockMvc.perform(post("/api/estoque/pecas/entrada")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("não encontrada")));
    }

    @Test
    @DisplayName("POST /api/estoque/insumos/saida deve registrar saída de estoque de insumo")
    void deveRegistrarSaidaInsumo() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 5, "Uso em OS #456"
        );

        MovimentacaoEstoqueResponseDTO response = new MovimentacaoEstoqueResponseDTO(
                UUID.randomUUID(),
                itemId,
                TipoItem.INSUMO,
                TipoMovimentacao.SAIDA,
                5,
                30,
                25,
                "Uso em OS #456",
                LocalDateTime.now()
        );

        when(registrarSaidaInsumo.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/estoque/insumos/saida")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tipoItem").value("INSUMO"))
                .andExpect(jsonPath("$.tipoMovimentacao").value("SAIDA"))
                .andExpect(jsonPath("$.quantidade").value(5))
                .andExpect(jsonPath("$.quantidadeAtual").value(25));
    }

    @Test
    @DisplayName("GET /api/estoque/insumos/{id}/movimentacoes deve listar movimentações de insumo")
    void deveListarMovimentacoesInsumo() throws Exception {
        UUID itemId = UUID.randomUUID();
        List<MovimentacaoEstoqueResponseDTO> movimentacoes = Arrays.asList(
                new MovimentacaoEstoqueResponseDTO(
                        UUID.randomUUID(), itemId, TipoItem.INSUMO, TipoMovimentacao.ENTRADA,
                        20, 0, 20, "Compra inicial", LocalDateTime.now()
                ),
                new MovimentacaoEstoqueResponseDTO(
                        UUID.randomUUID(), itemId, TipoItem.INSUMO, TipoMovimentacao.SAIDA,
                        5, 20, 15, "Uso em OS", LocalDateTime.now()
                )
        );

        when(listarMovimentacoes.executePorItem(itemId, TipoItem.INSUMO))
                .thenReturn(movimentacoes);

        mockMvc.perform(get("/api/estoque/insumos/{id}/movimentacoes", itemId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].tipoItem").value("INSUMO"));
    }

    @Test
    @DisplayName("POST /api/estoque/insumos/entrada deve retornar 404 quando insumo não existe")
    void deveRetornar400QuandoInsumoNaoExiste() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 10, "Compra"
        );

        when(registrarEntradaInsumo.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenThrow(new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoNotFoundException("Insumo não encontrado com id: " + itemId));

        mockMvc.perform(post("/api/estoque/insumos/entrada")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("não encontrado")));
    }

    @Test
    @DisplayName("POST /api/estoque/pecas/entrada deve retornar 400 para PecaException")
    void deveRetornar400ParaPecaException() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 10, "Compra"
        );

        when(registrarEntradaPeca.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenThrow(new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException("Erro ao processar peça"));

        mockMvc.perform(post("/api/estoque/pecas/entrada")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Erro ao processar peça")));
    }

    @Test
    @DisplayName("POST /api/estoque/insumos/entrada deve retornar 400 para InsumoException")
    void deveRetornar400ParaInsumoException() throws Exception {
        UUID itemId = UUID.randomUUID();
        MovimentacaoEstoqueRequestDTO request = new MovimentacaoEstoqueRequestDTO(
                itemId, 10, "Compra"
        );

        when(registrarEntradaInsumo.execute(any(MovimentacaoEstoqueRequestDTO.class)))
                .thenThrow(new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoException("Erro ao processar insumo"));

        mockMvc.perform(post("/api/estoque/insumos/entrada")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Erro ao processar insumo")));
    }
}
