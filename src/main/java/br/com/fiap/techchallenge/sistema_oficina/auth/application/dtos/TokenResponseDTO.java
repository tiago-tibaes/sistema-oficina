package br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TokenResponseDTO(
    @JsonProperty("access_token")
    String accessToken,

    @JsonProperty("expires_in")
    Integer expiresIn,

    @JsonProperty("refresh_expires_in")
    Integer refreshExpiresIn,

    @JsonProperty("refresh_token")
    String refreshToken,

    @JsonProperty("token_type")
    String tokenType
) {}
