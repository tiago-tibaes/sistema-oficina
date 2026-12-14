package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.application.dtos;

public record ClienteRequestDTO(String nome, String email, String telefone, String cpf, String cnpj) {}
