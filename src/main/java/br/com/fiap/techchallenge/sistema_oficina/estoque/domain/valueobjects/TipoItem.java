package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects;

public enum TipoItem {
    PECA("Peça"),
    INSUMO("Insumo");

    private final String descricao;

    TipoItem(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
