package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl;

import java.util.List;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.ListarVeiculosUseCase;
import org.springframework.stereotype.Service;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;

@Service
public class ListarVeiculosUseCaseImpl implements ListarVeiculosUseCase {
    private final VeiculoRepository repository;

    public ListarVeiculosUseCaseImpl(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Veiculo> execute() {
        return repository.listarTodos();
    }
}
