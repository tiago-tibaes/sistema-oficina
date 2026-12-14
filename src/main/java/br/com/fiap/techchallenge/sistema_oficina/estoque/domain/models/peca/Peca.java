package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.*;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca.Categoria;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca.GarantiaPorKM;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.peca.Modelo;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
public class Peca {
    private final UUID id;
    private Nome nome;
    private Marca marca;
    private Modelo modelo;
    private Ano ano;
    private GarantiaPorKM garantiaPorKM;
    private GarantiaPorTempo garantiaPorTempo;
    private Categoria categoria;
    private Descricao descricao;
    private Codigo codigo;
    private Quantidade quantidade;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtExclusao;

    private Peca(
                    UUID id,
                    Nome nome,
                    Marca marca,
                    Modelo modelo,
                    Ano ano,
                    GarantiaPorKM garantiaPorKM,
                    GarantiaPorTempo garantiaPorTempo,
                    Categoria categoria,
                    Descricao descricao,
                    Codigo codigo,
                    Quantidade quantidade,
                    LocalDateTime dtCriacao,
                    LocalDateTime dtAtualizacao,
                    LocalDateTime dtExclusao
    ) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.nome = Objects.requireNonNull(nome, "nome é obrigatória");
        this.marca = Objects.requireNonNull(marca, "marca é obrigatória");
        this.modelo = Objects.requireNonNull(modelo, "modelo é obrigatório");
        this.ano = Objects.requireNonNull(ano, "ano é obrigatório");
        this.garantiaPorKM = Objects.requireNonNull(garantiaPorKM, "garantiaPorKM é obrigatório");
        this.garantiaPorTempo = Objects.requireNonNull(garantiaPorTempo, "garantiaPorTempo é obrigatório");
        this.categoria = Objects.requireNonNull(categoria, "categoria é obrigatória");
        this.descricao = Objects.requireNonNull(descricao, "descricao é obrigatória");
        this.quantidade = Objects.requireNonNull(quantidade, "quantidade é obrigatório");
        this.codigo = Objects.requireNonNull(codigo, "codigo é obrigatório");
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtExclusao = dtExclusao;
    }

    public static Peca criar(String nome,
                             String marca,
                             String modelo,
                             Integer ano,
                             Integer garantiaPorKM,
                             Integer  garantiaPorTempo,
                             String categoria,
                             String descricao,
                             String codigo,
                             Integer quantidade

    ) {
        LocalDateTime agora = LocalDateTime.now();
        return new Peca(
                            UUID.randomUUID(),
                            Nome.criar(nome),
                            Marca.criar(marca),
                            Modelo.criar(modelo),
                            Ano.criar(ano),
                            GarantiaPorKM.adicionar(garantiaPorKM),
                            GarantiaPorTempo.adicionar(garantiaPorTempo),
                            Categoria.criar(categoria),
                            Descricao.criar(descricao),
                            Codigo.criar(codigo),
                            Quantidade.adicionar(quantidade),
                            agora,
                            null,
                            null
        );
    }

    public static Peca reconstituir(
                                    UUID id,
                                    String nome,
                                    String marca,
                                    String descricao,
                                    String modelo,
                                    Integer ano,
                                    Integer garantiaPorKM,
                                    Integer garantiaPorTempo,
                                    String categoria,
                                    String codigo,
                                    Integer quantidade,
                                    LocalDateTime dtCriacao,
                                    LocalDateTime dtAtualizacao,
                                    LocalDateTime dtExclusao
) {
        return new Peca(
                id,
                Nome.criar(nome),
                Marca.criar(marca),
                Modelo.criar(modelo),
                Ano.criar(ano),
                GarantiaPorKM.adicionar(garantiaPorKM),
                GarantiaPorTempo.adicionar(garantiaPorTempo),
                Categoria.criar(categoria),
                Descricao.criar(descricao),
                Codigo.criar(codigo),
                Quantidade.adicionar(quantidade),
                dtCriacao,
                dtAtualizacao,
                dtExclusao
        );
    }

    public void atualizarDados(String nome,
                               String marca,
                               String descricao,
                               String modelo,
                               Integer ano,
                               Integer garantiaPorKM,
                               Integer  garantiaPorTempo,
                               String categoria,
                               String codigo,
                               Integer quantidade
    ) {         this.nome = Nome.criar(nome);
                this.marca = Marca.criar(marca);
                this.descricao = Descricao.criar(descricao);
                this.modelo = Modelo.criar(modelo);
                this.ano = Ano.criar(ano);
                this.garantiaPorKM = GarantiaPorKM.adicionar(garantiaPorKM);
                this.garantiaPorTempo = GarantiaPorTempo.adicionar(garantiaPorTempo);
                this.categoria = Categoria.criar(categoria);
                this.codigo = Codigo.criar(codigo);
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
            throw new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException(
                "Quantidade de entrada deve ser maior que zero");
        }
        Integer novaQuantidade = this.quantidade.getValor() + quantidadeEntrada;
        this.quantidade = Quantidade.adicionar(novaQuantidade);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void retirarEstoque(Integer quantidadeSaida) {
        if (quantidadeSaida == null || quantidadeSaida <= 0) {
            throw new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException(
                "Quantidade de saída deve ser maior que zero");
        }
        if (!temEstoqueDisponivel(quantidadeSaida)) {
            throw new br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaException(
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
