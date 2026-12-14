package br.com.fiap.techchallenge.sistema_oficina.auth.application;

import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.LoginRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.TokenResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.usecases.LoginUseCaseImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginUseCaseImplTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private LoginUseCaseImpl loginUseCase;

    private static final String ISSUER_URI = "http://localhost:8180/realms/sistema-oficina";
    private static final String CLIENT_ID = "sistema-oficina-api";
    private static final String CLIENT_SECRET = "test-secret";

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(loginUseCase, "issuerUri", ISSUER_URI);
        ReflectionTestUtils.setField(loginUseCase, "clientId", CLIENT_ID);
        ReflectionTestUtils.setField(loginUseCase, "clientSecret", CLIENT_SECRET);
        ReflectionTestUtils.setField(loginUseCase, "restTemplate", restTemplate);
    }

    @Test
    @DisplayName("LoginUseCaseImpl deve autenticar usuário com credenciais válidas")
    void autenticarComCredenciaisValidas() {
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");
        TokenResponseDTO expectedResponse = new TokenResponseDTO(
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
            300,
            1800,
            "refresh-token-here",
            "Bearer"
        );

        when(restTemplate.postForEntity(
            anyString(),
            any(HttpEntity.class),
            eq(TokenResponseDTO.class)
        )).thenReturn(new ResponseEntity<>(expectedResponse, HttpStatus.OK));

        TokenResponseDTO result = loginUseCase.execute(request);

        assertNotNull(result);
        assertEquals(expectedResponse.accessToken(), result.accessToken());
        assertEquals("Bearer", result.tokenType());
        verify(restTemplate, times(1)).postForEntity(
            anyString(),
            any(HttpEntity.class),
            eq(TokenResponseDTO.class)
        );
    }

    @Test
    @DisplayName("LoginUseCaseImpl deve enviar client_secret quando configurado")
    void enviarClientSecretQuandoConfigurado() {
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");
        TokenResponseDTO response = new TokenResponseDTO("token", 300, 1800, "refresh", "Bearer");

        @SuppressWarnings("unchecked")
        ArgumentCaptor<HttpEntity<MultiValueMap<String, String>>> entityCaptor = ArgumentCaptor.forClass(HttpEntity.class);

        when(restTemplate.postForEntity(
            anyString(),
            entityCaptor.capture(),
            eq(TokenResponseDTO.class)
        )).thenReturn(new ResponseEntity<>(response, HttpStatus.OK));

        loginUseCase.execute(request);

        HttpEntity<MultiValueMap<String, String>> capturedEntity = entityCaptor.getValue();
        MultiValueMap<String, String> body = capturedEntity.getBody();

        assertNotNull(body);
        assertEquals("password", body.getFirst("grant_type"));
        assertEquals(CLIENT_ID, body.getFirst("client_id"));
        assertEquals("admin", body.getFirst("username"));
        assertEquals("admin123", body.getFirst("password"));
        assertEquals(CLIENT_SECRET, body.getFirst("client_secret"));
    }

    @Test
    @DisplayName("LoginUseCaseImpl não deve enviar client_secret quando vazio")
    void naoEnviarClientSecretQuandoVazio() {
        ReflectionTestUtils.setField(loginUseCase, "clientSecret", "");
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");
        TokenResponseDTO response = new TokenResponseDTO("token", 300, 1800, "refresh", "Bearer");

        @SuppressWarnings("unchecked")
        ArgumentCaptor<HttpEntity<MultiValueMap<String, String>>> entityCaptor = ArgumentCaptor.forClass(HttpEntity.class);

        when(restTemplate.postForEntity(
            anyString(),
            entityCaptor.capture(),
            eq(TokenResponseDTO.class)
        )).thenReturn(new ResponseEntity<>(response, HttpStatus.OK));

        loginUseCase.execute(request);

        HttpEntity<MultiValueMap<String, String>> capturedEntity = entityCaptor.getValue();
        MultiValueMap<String, String> body = capturedEntity.getBody();

        assertNotNull(body);
        assertNull(body.getFirst("client_secret"));
    }

    @Test
    @DisplayName("LoginUseCaseImpl não deve enviar client_secret quando null")
    void naoEnviarClientSecretQuandoNull() {
        ReflectionTestUtils.setField(loginUseCase, "clientSecret", null);
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");
        TokenResponseDTO response = new TokenResponseDTO("token", 300, 1800, "refresh", "Bearer");

        @SuppressWarnings("unchecked")
        ArgumentCaptor<HttpEntity<MultiValueMap<String, String>>> entityCaptor = ArgumentCaptor.forClass(HttpEntity.class);

        when(restTemplate.postForEntity(
            anyString(),
            entityCaptor.capture(),
            eq(TokenResponseDTO.class)
        )).thenReturn(new ResponseEntity<>(response, HttpStatus.OK));

        loginUseCase.execute(request);

        HttpEntity<MultiValueMap<String, String>> capturedEntity = entityCaptor.getValue();
        MultiValueMap<String, String> body = capturedEntity.getBody();

        assertNotNull(body);
        assertNull(body.getFirst("client_secret"));
    }

    @Test
    @DisplayName("LoginUseCaseImpl deve construir URL corretamente com issuer-uri")
    void construirUrlCorretamente() {
        LoginRequestDTO request = new LoginRequestDTO("admin", "admin123");
        TokenResponseDTO response = new TokenResponseDTO("token", 300, 1800, "refresh", "Bearer");

        ArgumentCaptor<String> urlCaptor = ArgumentCaptor.forClass(String.class);

        when(restTemplate.postForEntity(
            urlCaptor.capture(),
            any(HttpEntity.class),
            eq(TokenResponseDTO.class)
        )).thenReturn(new ResponseEntity<>(response, HttpStatus.OK));

        loginUseCase.execute(request);

        String capturedUrl = urlCaptor.getValue();
        assertEquals(ISSUER_URI + "/protocol/openid-connect/token", capturedUrl);
    }

    @Test
    @DisplayName("LoginUseCaseImpl deve propagar exceção quando Keycloak retornar erro 401")
    void propagarExcecaoQuandoUnauthorized() {
        LoginRequestDTO request = new LoginRequestDTO("admin", "wrongpassword");

        when(restTemplate.postForEntity(
            anyString(),
            any(HttpEntity.class),
            eq(TokenResponseDTO.class)
        )).thenThrow(new HttpClientErrorException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        assertThrows(HttpClientErrorException.class, () -> loginUseCase.execute(request));
    }
}
