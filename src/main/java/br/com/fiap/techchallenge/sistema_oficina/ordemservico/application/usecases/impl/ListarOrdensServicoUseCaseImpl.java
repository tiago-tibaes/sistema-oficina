package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.usecases.ListarOrdensServicoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;

@Service
public class ListarOrdensServicoUseCaseImpl implements ListarOrdensServicoUseCase {
    private final OrdemServicoRepository repository;

    public ListarOrdensServicoUseCaseImpl(OrdemServicoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<OrdemServico> execute() {
        return repository.listarTodas();
    }
}
