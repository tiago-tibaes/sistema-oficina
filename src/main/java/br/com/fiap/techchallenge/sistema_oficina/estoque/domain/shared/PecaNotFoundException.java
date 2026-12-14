package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared;

public class PecaNotFoundException extends BusinessException {
    public PecaNotFoundException(String codigo) {
        super("Peca Not Found: " + codigo, "PECA_NOT_FOUND");
    }
}
