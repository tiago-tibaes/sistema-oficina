package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PecaRepository {
    Peca salvar(Peca peca);
    Optional<Peca> buscarPorId(UUID id);
    List<Peca> listarTodos();
    void deletar(UUID id);
}
