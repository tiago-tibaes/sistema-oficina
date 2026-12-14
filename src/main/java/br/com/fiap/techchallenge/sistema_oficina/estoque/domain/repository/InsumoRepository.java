package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InsumoRepository {
    Insumo salvar(Insumo insumo);
    Optional<Insumo> buscarPorId(UUID id);
    List<Insumo> listarTodos();
    void deletar(UUID id);
}
