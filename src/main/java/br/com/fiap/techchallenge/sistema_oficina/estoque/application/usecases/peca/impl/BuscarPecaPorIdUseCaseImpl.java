package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.BuscarPecaPorIdUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.shared.PecaConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BuscarPecaPorIdUseCaseImpl implements BuscarPecaPorIdUseCase {

    private final PecaRepository pecaRepository;
    private final PecaConverter converter;

    public BuscarPecaPorIdUseCaseImpl(PecaRepository pecaRepository, PecaConverter converter) {
        this.pecaRepository = pecaRepository;
        this.converter = converter;
    }

    @Override
    public PecaResponseDTO execute(UUID id) {
        Peca peca = pecaRepository.buscarPorId(id)
                .orElseThrow(() -> new PecaNotFoundException("Peça não encontrada com id: " + id));
        return converter.pecaToPecaResponseDTO(peca);
    }
}
