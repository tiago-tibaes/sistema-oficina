package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.AtualizarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.BuscarVeiculoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.CriarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.DeletarVeiculoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.ListarVeiculosUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class VeiculoControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public CriarVeiculoUseCase criarVeiculoUseCase() {
            return Mockito.mock(CriarVeiculoUseCase.class);
        }

        @Bean
        @Primary
        public BuscarVeiculoPorIdUseCase buscarVeiculoPorIdUseCase() {
            return Mockito.mock(BuscarVeiculoPorIdUseCase.class);
        }

        @Bean
        @Primary
        public ListarVeiculosUseCase listarVeiculosUseCase() {
            return Mockito.mock(ListarVeiculosUseCase.class);
        }

        @Bean
        @Primary
        public AtualizarVeiculoUseCase atualizarVeiculoUseCase() {
            return Mockito.mock(AtualizarVeiculoUseCase.class);
        }

        @Bean
        @Primary
        public DeletarVeiculoUseCase deletarVeiculoUseCase() {
            return Mockito.mock(DeletarVeiculoUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CriarVeiculoUseCase criarVeiculoUseCase;

    @Autowired
    private BuscarVeiculoPorIdUseCase buscarVeiculoPorIdUseCase;

    @Autowired
    private ListarVeiculosUseCase listarVeiculosUseCase;

    @Autowired
    private AtualizarVeiculoUseCase atualizarVeiculoUseCase;

    @Autowired
    private DeletarVeiculoUseCase deletarVeiculoUseCase;

    @Test
    @DisplayName("POST /api/veiculos deve criar veículo com dados válidos")
    void criarVeiculoComDadosValidos() throws Exception {
        UUID clienteId = UUID.randomUUID();
        VeiculoRequestDTO request = new VeiculoRequestDTO(clienteId, "ABC1234", "Toyota", "Corolla", 2023);
        Veiculo veiculo = Veiculo.criarNovo(clienteId, "ABC1234", "Toyota", "Corolla", 2023);

        when(criarVeiculoUseCase.execute(any(VeiculoRequestDTO.class))).thenReturn(veiculo);

        mockMvc.perform(post("/api/veiculos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.placa").value("ABC1234"))
            .andExpect(jsonPath("$.marca").value("Toyota"))
            .andExpect(jsonPath("$.modelo").value("Corolla"))
            .andExpect(jsonPath("$.ano").value(2023))
            .andExpect(jsonPath("$.dtCriacao").exists())
            .andExpect(jsonPath("$.dtExclusao").doesNotExist());
    }

    @Test
    @DisplayName("POST /api/veiculos deve retornar 400 com placa inválida")
    void criarVeiculoComPlacaInvalida() throws Exception {
        VeiculoRequestDTO request = new VeiculoRequestDTO(UUID.randomUUID(), "INVALIDA", "Toyota", "Corolla", 2023);

        when(criarVeiculoUseCase.execute(any(VeiculoRequestDTO.class)))
            .thenThrow(new DomainException("Placa inválida"));

        mockMvc.perform(post("/api/veiculos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Placa inválida")));
    }

    @Test
    @DisplayName("GET /api/veiculos/{id} deve retornar veículo quando existir")
    void buscarVeiculoPorId() throws Exception {
        UUID id = UUID.randomUUID();
        Veiculo veiculo = Veiculo.criarNovo("ABC1234", "Honda", "Civic", 2022);

        when(buscarVeiculoPorIdUseCase.execute(id)).thenReturn(veiculo);

        mockMvc.perform(get("/api/veiculos/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.placa").value("ABC1234"))
            .andExpect(jsonPath("$.marca").value("Honda"))
            .andExpect(jsonPath("$.modelo").value("Civic"));
    }

    @Test
    @DisplayName("GET /api/veiculos/{id} deve retornar 400 quando não existir")
    void buscarVeiculoInexistente() throws Exception {
        UUID id = UUID.randomUUID();

        when(buscarVeiculoPorIdUseCase.execute(id))
            .thenThrow(new DomainException("Veículo não encontrado"));

        mockMvc.perform(get("/api/veiculos/{id}", id))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("não encontrado")));
    }

    @Test
    @DisplayName("GET /api/veiculos deve retornar lista de veículos")
    void listarVeiculos() throws Exception {
        List<Veiculo> veiculos = Arrays.asList(
            Veiculo.criarNovo("ABC1234", "Fiat", "Uno", 2020),
            Veiculo.criarNovo("XYZ9876", "Ford", "Ka", 2021)
        );

        when(listarVeiculosUseCase.execute()).thenReturn(veiculos);

        mockMvc.perform(get("/api/veiculos"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].placa").value("ABC1234"))
            .andExpect(jsonPath("$[1].placa").value("XYZ9876"));
    }

    @Test
    @DisplayName("PUT /api/veiculos/{id} deve atualizar veículo")
    void atualizarVeiculo() throws Exception {
        UUID id = UUID.randomUUID();
        VeiculoRequestDTO request = new VeiculoRequestDTO(UUID.randomUUID(), "ABC1234", "Volkswagen", "Gol G6", 2021);
        Veiculo veiculo = Veiculo.criarNovo("ABC1234", "Volkswagen", "Gol", 2020);
        veiculo.atualizarDados("Volkswagen", "Gol G6", 2021);

        when(atualizarVeiculoUseCase.execute(any(UUID.class), any(VeiculoRequestDTO.class)))
            .thenReturn(veiculo);

        mockMvc.perform(put("/api/veiculos/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.modelo").value("Gol G6"))
            .andExpect(jsonPath("$.ano").value(2021));
    }

    @Test
    @DisplayName("DELETE /api/veiculos/{id} deve deletar veículo")
    void deletarVeiculo() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/api/veiculos/{id}", id))
            .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("POST /api/veiculos deve retornar 400 com ano inválido")
    void criarVeiculoComAnoInvalido() throws Exception {
        VeiculoRequestDTO request = new VeiculoRequestDTO(UUID.randomUUID(), "ABC1234", "Toyota", "Corolla", 1899);

        when(criarVeiculoUseCase.execute(any(VeiculoRequestDTO.class)))
            .thenThrow(new DomainException("Ano inválido"));

        mockMvc.perform(post("/api/veiculos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Ano inválido")));
    }
}
