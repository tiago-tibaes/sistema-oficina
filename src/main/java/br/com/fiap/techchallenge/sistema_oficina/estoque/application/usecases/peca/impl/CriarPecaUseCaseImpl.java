package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.peca.PecaResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.CriarPecaUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.peca.shared.PecaConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CriarPecaUseCaseImpl implements CriarPecaUseCase {

    private final PecaRepository pecaRepository;
    private final PecaConverter converter;

    public CriarPecaUseCaseImpl(PecaRepository pecaRepository, PecaConverter converter) {
        this.pecaRepository = pecaRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public PecaResponseDTO execute(PecaRequestDTO request) {
        Peca novaPeca = Peca.criar(
                request.nome(),
                request.marca(),
                request.modelo(),
                request.ano(),
                request.garantiaPorKm(),
                request.garantiaPorTempo(),
                request.categoria(),
                request.descricao(),
                request.codigo(),
                request.quantidade()
        );
        Peca pecaSalva = pecaRepository.salvar(novaPeca);
        return converter.pecaToPecaResponseDTO(pecaSalva);
    }
}
