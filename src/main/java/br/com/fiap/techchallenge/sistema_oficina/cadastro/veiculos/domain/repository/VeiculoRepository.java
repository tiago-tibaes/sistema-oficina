package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;

public interface VeiculoRepository {
    Veiculo salvar(Veiculo veiculo);
    Optional<Veiculo> buscarPorId(UUID id);
    List<Veiculo> listarTodos();
    List<Veiculo> buscarPorClienteId(UUID clienteId);
    void deletar(UUID id);
}
