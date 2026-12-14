package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.ListarInsumoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.shared.InsumoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListarInsumoUseCaseImpl implements ListarInsumoUseCase {

    private final InsumoRepository insumoRepository;
    private final InsumoConverter converter;

    public ListarInsumoUseCaseImpl(InsumoRepository insumoRepository, InsumoConverter converter) {
        this.insumoRepository = insumoRepository;
        this.converter = converter;
    }

    @Override
    public List<InsumoResponseDTO> execute() {
        return insumoRepository.listarTodos().stream()
                .map(converter::insumoToInsumoResponseDTO)
                .collect(Collectors.toList());
    }
}
