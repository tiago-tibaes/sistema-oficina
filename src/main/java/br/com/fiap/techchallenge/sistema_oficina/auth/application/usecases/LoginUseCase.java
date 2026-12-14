package br.com.fiap.techchallenge.sistema_oficina.auth.application.usecases;

import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.LoginRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.auth.application.dtos.TokenResponseDTO;

public interface LoginUseCase {
    TokenResponseDTO execute(LoginRequestDTO request);
}
