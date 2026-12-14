package br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects;

public enum StatusOrcamento {
    RASCUNHO("Rascunho"),
    ENVIADO("Enviado ao Cliente"),
    APROVADO("Aprovado"),
    REJEITADO("Rejeitado"),
    EXPIRADO("Expirado"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusOrcamento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
