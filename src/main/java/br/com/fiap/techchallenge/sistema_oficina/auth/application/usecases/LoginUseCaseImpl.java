package br.com.fiap.techchallenge.sistema_oficina.auth.application.usecases;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.LoginRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.TokenResponseDTO;

@Service
public class LoginUseCaseImpl implements LoginUseCase {

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String issuerUri;

    @Value("${keycloak.client.id:sistema-oficina-api}")
    private String clientId;

    @Value("${keycloak.client.secret:}")
    private String clientSecret;

    private final RestTemplate restTemplate;

    public LoginUseCaseImpl() {
        this.restTemplate = new RestTemplate();
    }

    @Override
    public TokenResponseDTO execute(LoginRequestDTO request) {
        String tokenUrl = issuerUri + "/protocol/openid-connect/token";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", clientId);
        body.add("username", request.username());
        body.add("password", request.password());

        if (clientSecret != null && !clientSecret.isEmpty()) {
            body.add("client_secret", clientSecret);
        }

        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<TokenResponseDTO> response = restTemplate.postForEntity(
            tokenUrl,
            requestEntity,
            TokenResponseDTO.class
        );

        return response.getBody();
    }
}
