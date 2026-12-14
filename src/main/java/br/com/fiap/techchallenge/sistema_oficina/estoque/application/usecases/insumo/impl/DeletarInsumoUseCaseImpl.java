package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.DeletarInsumoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeletarInsumoUseCaseImpl implements DeletarInsumoUseCase {

    private final InsumoRepository repository;

    public DeletarInsumoUseCaseImpl(InsumoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void execute(UUID id) {
        Insumo insumo = repository.buscarPorId(id)
                .orElseThrow(() -> new InsumoNotFoundException("Insumo não encontrado com id: " + id));

        insumo.excluir();
        repository.salvar(insumo);
    }
}
