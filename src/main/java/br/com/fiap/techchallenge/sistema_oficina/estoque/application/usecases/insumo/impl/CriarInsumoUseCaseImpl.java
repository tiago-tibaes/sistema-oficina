package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.CriarInsumoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.shared.InsumoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CriarInsumoUseCaseImpl implements CriarInsumoUseCase {

    private final InsumoRepository insumoRepository;
    private final InsumoConverter converter;

    public CriarInsumoUseCaseImpl(InsumoRepository insumoRepository, InsumoConverter converter) {
        this.insumoRepository = insumoRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public InsumoResponseDTO execute(InsumoRequestDTO request) {
        Insumo novoInsumo = Insumo.criar(
                request.nome(),
                request.marca(),
                request.ano(),
                request.descricao(),
                request.tipoBase(),
                request.viscosidade(),
                request.codigo(),
                request.especificacao(),
                request.garantiaPorTempo(),
                request.quantidade()
        );
        Insumo insumoSalvo = insumoRepository.salvar(novoInsumo);
        return converter.insumoToInsumoResponseDTO(insumoSalvo);
    }
}
