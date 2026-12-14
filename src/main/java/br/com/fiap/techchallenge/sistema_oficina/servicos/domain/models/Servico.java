package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.valueobjects.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
public class Servico {

    private final UUID id;
    private Nome nome;
    private Descricao descricao;
    private Preco preco;
    private TempoEstimado tempoEstimado;
    private Categoria categoria;
    private final LocalDateTime dtCriacao;
    private LocalDateTime dtAtualizacao;
    private LocalDateTime dtExclusao;

    private Servico(UUID id,
                    Nome nome,
                    Descricao descricao,
                    Preco preco,
                    TempoEstimado tempoEstimado,
                    Categoria categoria,
                    LocalDateTime dtCriacao,
                    LocalDateTime dtAtualizacao,
                    LocalDateTime dtExclusao) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.nome = Objects.requireNonNull(nome, "nome é obrigatório");
        this.descricao = Objects.requireNonNull(descricao, "descricao é obrigatória");
        this.preco = Objects.requireNonNull(preco, "preco é obrigatório");
        this.tempoEstimado = Objects.requireNonNull(tempoEstimado, "tempoEstimado é obrigatório");
        this.categoria = Objects.requireNonNull(categoria, "categoria é obrigatória");
        this.dtCriacao = Objects.requireNonNull(dtCriacao, "dtCriacao é obrigatória");
        this.dtAtualizacao = dtAtualizacao;
        this.dtExclusao = dtExclusao;
    }

    public static Servico criar(String nome,
                                 String descricao,
                                 BigDecimal preco,
                                 Integer tempoEstimado,
                                 String categoria) {
        LocalDateTime agora = LocalDateTime.now();
        return new Servico(
                UUID.randomUUID(),
                Nome.criar(nome),
                Descricao.criar(descricao),
                Preco.criar(preco),
                TempoEstimado.criar(tempoEstimado),
                Categoria.criar(categoria),
                agora,
                null,
                null
        );
    }

    public static Servico reconstituir(UUID id,
                                        String nome,
                                        String descricao,
                                        BigDecimal preco,
                                        Integer tempoEstimado,
                                        String categoria,
                                        LocalDateTime dtCriacao,
                                        LocalDateTime dtAtualizacao,
                                        LocalDateTime dtExclusao) {
        return new Servico(
                id,
                Nome.criar(nome),
                Descricao.criar(descricao),
                Preco.criar(preco),
                TempoEstimado.criar(tempoEstimado),
                Categoria.criar(categoria),
                dtCriacao,
                dtAtualizacao,
                dtExclusao
        );
    }

    public void atualizarDados(String nome,
                               String descricao,
                               BigDecimal preco,
                               Integer tempoEstimado,
                               String categoria) {
        this.nome = Nome.criar(nome);
        this.descricao = Descricao.criar(descricao);
        this.preco = Preco.criar(preco);
        this.tempoEstimado = TempoEstimado.criar(tempoEstimado);
        this.categoria = Categoria.criar(categoria);
        this.dtAtualizacao = LocalDateTime.now();
    }

    public void excluir() {
        this.dtExclusao = LocalDateTime.now();
    }

    public void restaurar() {
        this.dtExclusao = null;
    }

    public boolean isAtivo() {
        return dtExclusao == null;
    }
}
