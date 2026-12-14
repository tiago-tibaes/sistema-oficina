package br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects;

public enum TipoItemOS {
    SERVICO("Serviço"),
    PECA("Peça"),
    INSUMO("Insumo");

    private final String descricao;

    TipoItemOS(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
