package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

public enum TipoMovimentacao {
    ENTRADA("Entrada de estoque"),
    SAIDA("Saída de estoque");

    private final String descricao;

    TipoMovimentacao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
