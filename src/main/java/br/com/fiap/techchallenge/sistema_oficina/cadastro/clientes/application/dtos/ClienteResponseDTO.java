package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record ClienteResponseDTO(UUID id, String nome, String email, String telefone, String cpf, String cnpj,
                                   LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {}
