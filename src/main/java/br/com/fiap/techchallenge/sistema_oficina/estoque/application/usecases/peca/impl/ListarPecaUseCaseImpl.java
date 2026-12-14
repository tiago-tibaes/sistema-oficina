package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.ListarPecaUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.shared.PecaConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListarPecaUseCaseImpl implements ListarPecaUseCase {

    private final PecaRepository pecaRepository;
    private final PecaConverter converter;

    public ListarPecaUseCaseImpl(PecaRepository pecaRepository, PecaConverter converter) {
        this.pecaRepository = pecaRepository;
        this.converter = converter;
    }

    @Override
    public List<PecaResponseDTO> execute() {
        return pecaRepository.listarTodos().stream()
                .map(converter::pecaToPecaResponseDTO)
                .collect(Collectors.toList());
    }
}
