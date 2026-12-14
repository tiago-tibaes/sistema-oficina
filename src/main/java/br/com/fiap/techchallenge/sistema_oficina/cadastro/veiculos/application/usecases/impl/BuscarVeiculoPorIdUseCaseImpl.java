package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.BuscarVeiculoPorIdUseCase;
import org.springframework.stereotype.Service;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;

@Service
public class BuscarVeiculoPorIdUseCaseImpl implements BuscarVeiculoPorIdUseCase {
    private final VeiculoRepository repository;

    public BuscarVeiculoPorIdUseCaseImpl(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Veiculo execute(UUID id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new DomainException("Veículo não encontrado"));
    }
}
