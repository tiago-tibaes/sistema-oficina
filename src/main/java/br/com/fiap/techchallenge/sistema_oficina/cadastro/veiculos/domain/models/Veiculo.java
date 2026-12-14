package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Ano;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Marca;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Modelo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.valueobjects.Placa;

public class Veiculo {
    private final UUID id;
    private UUID clienteId;
    private final Placa placa;
    private Marca marca;
    private Modelo modelo;
    private Ano ano;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtExclusao;

    private Veiculo(UUID id, UUID clienteId, Placa placa, Marca marca, Modelo modelo, Ano ano,
                    LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.clienteId = clienteId;
        this.placa = Objects.requireNonNull(placa, "placa é obrigatória");
        this.marca = Objects.requireNonNull(marca, "marca é obrigatória");
        this.modelo = Objects.requireNonNull(modelo, "modelo é obrigatório");
        this.ano = Objects.requireNonNull(ano, "ano é obrigatório");
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtExclusao = dtExclusao;
    }

    public static Veiculo criarNovo(String placa, String marca, String modelo, Integer ano) {
        return criarNovo(null, placa, marca, modelo, ano);
    }

    public static Veiculo criarNovo(UUID clienteId, String placa, String marca, String modelo, Integer ano) {
        LocalDateTime agora = LocalDateTime.now();
        return new Veiculo(
            UUID.randomUUID(),
            clienteId,
            Placa.criar(placa),
            Marca.criar(marca),
            Modelo.criar(modelo),
            Ano.criar(ano),
            agora,
            null,
            null
        );
    }

    public static Veiculo reconstituir(UUID id, String placa, String marca, String modelo, Integer ano,
                                        LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {
        return reconstituir(id, null, placa, marca, modelo, ano, dtCriacao, dtAtualizacao, dtExclusao);
    }

    public static Veiculo reconstituir(UUID id, UUID clienteId, String placa, String marca, String modelo, Integer ano,
                                        LocalDateTime dtCriacao, LocalDateTime dtAtualizacao, LocalDateTime dtExclusao) {
        return new Veiculo(
            id,
            clienteId,
            Placa.criar(placa),
            Marca.criar(marca),
            Modelo.criar(modelo),
            Ano.criar(ano),
            dtCriacao,
            dtAtualizacao,
            dtExclusao
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getClienteId() {
        return clienteId;
    }

    public Placa getPlaca() {
        return placa;
    }

    public Marca getMarca() {
        return marca;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public Ano getAno() {
        return ano;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public LocalDateTime getDtAtualizacao() {
        return dtAtualizacao;
    }

    public LocalDateTime getDtExclusao() {
        return dtExclusao;
    }

    public boolean isAtivo() {
        return dtExclusao == null;
    }

    public void atualizarDados(String marca, String modelo, Integer ano) {
        this.marca = Marca.criar(marca);
        this.modelo = Modelo.criar(modelo);
        this.ano = Ano.criar(ano);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void excluir() {
        this.dtExclusao = LocalDateTime.now();
    }

    public void restaurar() {
        this.dtExclusao = null;
    }

    public void vincularCliente(UUID clienteId) {
        this.clienteId = clienteId;
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void desvincularCliente() {
        this.clienteId = null;
        this.dtAtualizacao = LocalDateTime.now();
    }
}
