package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.BuscarVeiculosPorClienteUseCase;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class BuscarVeiculosPorClienteUseCaseImpl implements BuscarVeiculosPorClienteUseCase {

    private final VeiculoRepository repository;

    public BuscarVeiculosPorClienteUseCaseImpl(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Veiculo> execute(UUID clienteId) {
        return repository.buscarPorClienteId(clienteId);
    }
}

