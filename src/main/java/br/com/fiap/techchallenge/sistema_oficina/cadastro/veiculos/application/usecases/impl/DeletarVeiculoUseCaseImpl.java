package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.impl;

import java.util.UUID;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.application.usecases.DeletarVeiculoUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.models.Veiculo;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.domain.repository.VeiculoRepository;

@Service
public class DeletarVeiculoUseCaseImpl implements DeletarVeiculoUseCase {
    private final VeiculoRepository repository;

    public DeletarVeiculoUseCaseImpl(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void execute(UUID id) {
        Veiculo existente = repository.buscarPorId(id)
                .orElseThrow(() -> new DomainException("Veículo não encontrado"));

        existente.excluir();
        repository.salvar(existente);
    }
}
