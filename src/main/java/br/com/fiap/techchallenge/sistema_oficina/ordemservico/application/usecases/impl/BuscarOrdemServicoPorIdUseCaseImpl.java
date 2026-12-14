package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.BuscarOrdemServicoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;

@Service
public class BuscarOrdemServicoPorIdUseCaseImpl implements BuscarOrdemServicoPorIdUseCase {
    private final OrdemServicoRepository repository;

    public BuscarOrdemServicoPorIdUseCaseImpl(OrdemServicoRepository repository) {
        this.repository = repository;
    }

    @Override
    public OrdemServico execute(UUID id) {
        return repository.buscarPorId(id)
            .orElseThrow(() -> new DomainException("Ordem de serviço não encontrada"));
    }
}

