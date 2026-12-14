package br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository;

import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.models.Servico;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ServicoRepository {
    Servico salvar(Servico servico);
    Optional<Servico> buscarPorId(UUID id);
    List<Servico> listarTodos();
    void deletar(UUID id);
}
