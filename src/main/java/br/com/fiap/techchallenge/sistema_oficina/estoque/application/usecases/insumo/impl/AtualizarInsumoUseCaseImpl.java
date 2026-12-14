package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.insumo.InsumoResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.AtualizarInsumoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.insumo.shared.InsumoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AtualizarInsumoUseCaseImpl implements AtualizarInsumoUseCase {

    private final InsumoRepository repository;
    private final InsumoConverter converter;

    public AtualizarInsumoUseCaseImpl(InsumoRepository repository, InsumoConverter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public InsumoResponseDTO execute(UUID id, InsumoRequestDTO request) {
        Insumo insumo = repository.buscarPorId(id)
                .orElseThrow(() -> new InsumoNotFoundException("Insumo não encontrado com id: " + id));

        insumo.atualizarDados(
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

        Insumo insumoAtualizado = repository.salvar(insumo);
        return converter.insumoToInsumoResponseDTO(insumoAtualizado);
    }
}
