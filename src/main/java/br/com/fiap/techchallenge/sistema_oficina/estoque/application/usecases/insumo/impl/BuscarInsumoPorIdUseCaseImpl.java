package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.BuscarInsumoPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.shared.InsumoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BuscarInsumoPorIdUseCaseImpl implements BuscarInsumoPorIdUseCase {

    private final InsumoRepository repository;
    private final InsumoConverter converter;

    public BuscarInsumoPorIdUseCaseImpl(InsumoRepository repository, InsumoConverter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    @Override
    public InsumoResponseDTO execute(UUID id) {
        Insumo insumo = repository.buscarPorId(id)
                .orElseThrow(() -> new InsumoNotFoundException("Insumo não encontrado com id: " + id));
        return converter.insumoToInsumoResponseDTO(insumo);
    }
}
