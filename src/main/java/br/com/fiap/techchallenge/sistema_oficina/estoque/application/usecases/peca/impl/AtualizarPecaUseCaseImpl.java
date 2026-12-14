package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.AtualizarPecaUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.shared.PecaConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AtualizarPecaUseCaseImpl implements AtualizarPecaUseCase {

    private final PecaRepository repository;
    private final PecaConverter converter;

    public AtualizarPecaUseCaseImpl(PecaRepository repository, PecaConverter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public PecaResponseDTO execute(UUID id, PecaRequestDTO request) {
        Peca peca = repository.buscarPorId(id)
                .orElseThrow(() -> new PecaNotFoundException("Peça não encontrada com id: " + id));

        peca.atualizarDados(
                request.nome(),
                request.marca(),
                request.descricao(),
                request.modelo(),
                request.ano(),
                request.garantiaPorKm(),
                request.garantiaPorTempo(),
                request.categoria(),
                request.codigo(),
                request.quantidade()
        );

        Peca pecaAtualizada = repository.salvar(peca);
        return converter.pecaToPecaResponseDTO(pecaAtualizada);
    }
}
