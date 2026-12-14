package br.com.fiap.techchallenge.sistema_oficina.auth.api;

import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.LoginRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.TokenResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.usecases.LoginUseCase;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.HttpClientErrorException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
public class AuthControllerIntegrationTest {

    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public LoginUseCase loginUseCase() {
            return Mockito.mock(LoginUseCase.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private LoginUseCase loginUseCase;

    @Test
    @DisplayName("AuthController deve retornar token com credenciais válidas")
    void retornarTokenComCredenciaisValidas() throws Exception {
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");
        TokenResponseDTO response = new TokenResponseDTO(
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
            300,
            1800,
            "refresh-token-here",
            "Bearer"
        );

        when(loginUseCase.execute(any(LoginRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.access_token").value(response.accessToken()))
            .andExpect(jsonPath("$.token_type").value("Bearer"))
            .andExpect(jsonPath("$.expires_in").value(300))
            .andExpect(jsonPath("$.refresh_token").value(response.refreshToken()));
    }

    @Test
    @DisplayName("AuthController deve retornar 401 com credenciais inválidas")
    void retornar401ComCredenciaisInvalidas() throws Exception {
        LoginRequestDTO request = new LoginRequestDTO("admin", "wrongpassword");

        when(loginUseCase.execute(any(LoginRequestDTO.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas"));

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$").value(org.hamcrest.Matchers.containsString("autenticação")));
    }

    @Test
    @DisplayName("AuthController deve retornar 400 quando username estiver em branco")
    void retornar400QuandoUsernameVazio() throws Exception {
        LoginRequestDTO request = new LoginRequestDTO("", "password");

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("AuthController deve retornar 400 quando password estiver em branco")
    void retornar400QuandoPasswordVazio() throws Exception {
        LoginRequestDTO request = new LoginRequestDTO("admin", "");

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("AuthController deve retornar 400 quando body estiver vazio")
    void retornar400QuandoBodyVazio() throws Exception {
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
            .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("AuthController deve aceitar JSON válido")
    void aceitarJsonValido() throws Exception {
        TokenResponseDTO response = new TokenResponseDTO(
            "token",
            300,
            1800,
            "refresh",
            "Bearer"
        );

        when(loginUseCase.execute(any(LoginRequestDTO.class))).thenReturn(response);

        String validJson = "{\"username\":\"admin\",\"password\":\"admin123\"}";

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(validJson))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.access_token").exists());
    }

    @Test
    @DisplayName("AuthController deve retornar erro apropriado para outros erros HTTP do Keycloak")
    void retornarErroApropriado() throws Exception {
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");

        when(loginUseCase.execute(any(LoginRequestDTO.class)))
            .thenThrow(new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Bad Request"));

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$").value(org.hamcrest.Matchers.containsString("Erro na autenticação")));
    }
}
