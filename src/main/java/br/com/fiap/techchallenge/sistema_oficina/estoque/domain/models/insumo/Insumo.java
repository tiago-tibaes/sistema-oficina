package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.*;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo.Especificacao;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo.TipoBase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.insumo.Viscosidade;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import lombok.Getter;

@Getter
public class Insumo {
    private final UUID id;
    private Nome nome;
    private Marca marca;
    private Ano ano;
    private Descricao descricao;
    private TipoBase tipoBase;
    private Viscosidade viscosidade;
    private Codigo codigo;
    private Especificacao especificacao;
    private GarantiaPorTempo garantiaPorTempo;
    private Quantidade quantidade;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtExclusao;

    private Insumo(
            UUID id,
            Nome nome,
            Marca marca,
            Ano ano,
            Descricao descricao,
            TipoBase tipoBase,
            Viscosidade viscosidade,
            Codigo codigo,
            Especificacao especificacao,
            GarantiaPorTempo garantiaPorTempo,
            Quantidade quantidade,
            LocalDateTime dtCriacao,
            LocalDateTime dtAtualizacao,
            LocalDateTime dtExclusao
    ){
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.nome = Objects.requireNonNull(nome, "nome é obrigatória");
        this.marca = Objects.requireNonNull(marca, "marca é obrigatória");
        this.ano = Objects.requireNonNull(ano, "ano é obrigatório");
        this.descricao = Objects.requireNonNull(descricao, "descricao é obrigatória");
        this.tipoBase = Objects.requireNonNull(tipoBase, "tipoBase é obrigatório");
        this.viscosidade = Objects.requireNonNull(viscosidade, "viscosidade é obrigatório");
        this.codigo = Objects.requireNonNull(codigo, "codigo é obrigatório");
        this.especificacao = Objects.requireNonNull(especificacao, "especificacao é obrigatório");
        this.garantiaPorTempo = Objects.requireNonNull(garantiaPorTempo, "garantiaPorTempo é obrigatório");
        this.quantidade = Objects.requireNonNull(quantidade, "quantidade é obrigatório");
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtExclusao = dtExclusao;
    }

    public static Insumo criar(  String nome,
                                 String marca,
                                 Integer ano,
                                 String descricao,
                                 String tipoBase,
                                 String viscosidade,
                                 String codigo,
                                 String especificacao,
                                 Integer  garantiaPorTempo,
                                 Integer quantidade
    ) {
        LocalDateTime agora = LocalDateTime.now();
        return new Insumo(  UUID.randomUUID(),
                            Nome.criar(nome),
                            Marca.criar(marca),
                            Ano.criar(ano),
                            Descricao.criar(descricao),
                            TipoBase.criar(tipoBase),
                            Viscosidade.criar(viscosidade),
                            Codigo.criar(codigo),
                            Especificacao.criar(especificacao),
                            GarantiaPorTempo.adicionar(garantiaPorTempo),
                            Quantidade.adicionar(quantidade),
                            agora,
                            null,
                            null
        );
    }

    public static Insumo reconstituir(
            UUID id,
            String nome,
            String marca,
            Integer ano,
            String descricao,
            String tipoBase,
            String viscosidade,
            String codigo,
            String especificacao,
            Integer  garantiaPorTempo,
            Integer quantidade,
            LocalDateTime dtCriacao,
            LocalDateTime dtAtualizacao,
            LocalDateTime dtExclusao
    ) {
        return new Insumo(
                id,
                Nome.criar(nome),
                Marca.criar(marca),
                Ano.criar(ano),
                Descricao.criar(descricao),
                TipoBase.criar(tipoBase),
                Viscosidade.criar(viscosidade),
                Codigo.criar(codigo),
                Especificacao.criar(especificacao),
                GarantiaPorTempo.adicionar(garantiaPorTempo),
                Quantidade.adicionar(quantidade),
                dtCriacao,
                dtAtualizacao,
                dtExclusao
        );
    }

    public void atualizarDados(String nome,
                               String marca,
                               Integer ano,
                               String descricao,
                               String tipoBase,
                               String viscosidade,
                               String codigo,
                               String especificacao,
                               Integer  garantiaPorTempo,
                               Integer quantidade
    ) {
        this.nome = Nome.criar(nome);
        this.marca = Marca.criar(marca);
        this.ano = Ano.criar(ano);
        this.descricao = Descricao.criar(descricao);
        this.tipoBase = TipoBase.criar(tipoBase);
        this.viscosidade = Viscosidade.criar(viscosidade);
        this.codigo = Codigo.criar(codigo);
        this.especificacao = Especificacao.criar(especificacao);
        this.garantiaPorTempo = GarantiaPorTempo.adicionar(garantiaPorTempo);
        this.quantidade = Quantidade.adicionar(quantidade);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void excluir() {
        this.dtExclusao = LocalDateTime.now();
    }

    public void restaurar() {
        this.dtExclusao = null;
    }

    public void adicionarEstoque(Integer quantidadeEntrada) {
        if (quantidadeEntrada == null || quantidadeEntrada <= 0) {
            throw new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoException(
                "Quantidade de entrada deve ser maior que zero");
        }
        Integer novaQuantidade = this.quantidade.getValor() + quantidadeEntrada;
        this.quantidade = Quantidade.adicionar(novaQuantidade);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void retirarEstoque(Integer quantidadeSaida) {
        if (quantidadeSaida == null || quantidadeSaida <= 0) {
            throw new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoException(
                "Quantidade de saída deve ser maior que zero");
        }
        if (!temEstoqueDisponivel(quantidadeSaida)) {
            throw new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoException(
                "Estoque insuficiente. Disponível: " + this.quantidade.getValor() + ", Solicitado: " + quantidadeSaida);
        }
        Integer novaQuantidade = this.quantidade.getValor() - quantidadeSaida;
        this.quantidade = Quantidade.adicionar(novaQuantidade);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public boolean temEstoqueDisponivel(Integer quantidadeSolicitada) {
        return this.quantidade.getValor() >= quantidadeSolicitada;
    }

    public Integer getQuantidadeEmEstoque() {
        return this.quantidade.getValor();
    }

}

