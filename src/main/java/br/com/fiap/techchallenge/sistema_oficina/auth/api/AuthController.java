package br.com.fiap.techchallenge.sistema_oficina.auth.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.LoginRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.TokenResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.usecases.LoginUseCase;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        TokenResponseDTO token = loginUseCase.execute(request);
        return ResponseEntity.ok(token);
    }

    @ExceptionHandler(HttpClientErrorException.Unauthorized.class)
    public ResponseEntity<String> handleUnauthorized(HttpClientErrorException.Unauthorized ignored) {
        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body("Credenciais inválidas");
    }

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<String> handleClientError(HttpClientErrorException ex) {
        return ResponseEntity
            .status(ex.getStatusCode())
            .body("Erro na autenticação: " + ex.getMessage());
    }
}
