package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.AtualizarVeiculoUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.dtos.VeiculoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;

@Service
public class AtualizarVeiculoUseCaseImpl implements AtualizarVeiculoUseCase {
    private final VeiculoRepository repository;

    public AtualizarVeiculoUseCaseImpl(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Veiculo execute(UUID id, VeiculoRequestDTO request) {
        Veiculo veiculo = repository.buscarPorId(id)
                .orElseThrow(() -> new DomainException("Veículo não encontrado"));

        if (request.clienteId() != null) {
            veiculo.vincularCliente(request.clienteId());
        } else {
            veiculo.desvincularCliente();
        }

        veiculo.atualizarDados(request.marca(), request.modelo(), request.ano());
        return repository.salvar(veiculo);
    }
}
