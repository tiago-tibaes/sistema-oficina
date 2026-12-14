package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.ListarMovimentacoesUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.shared.MovimentacaoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.MovimentacaoEstoqueRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ListarMovimentacoesUseCaseImpl implements ListarMovimentacoesUseCase {

    private final MovimentacaoEstoqueRepository movimentacaoRepository;
    private final MovimentacaoConverter converter;

    public ListarMovimentacoesUseCaseImpl(MovimentacaoEstoqueRepository movimentacaoRepository,
                                           MovimentacaoConverter converter) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.converter = converter;
    }

    @Override
    public List<MovimentacaoEstoqueResponseDTO> executePorItem(UUID itemId, TipoItem tipoItem) {
        return movimentacaoRepository.listarPorItem(itemId, tipoItem)
                .stream()
                .map(converter::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<MovimentacaoEstoqueResponseDTO> executeTodas() {
        return movimentacaoRepository.listarTodas()
                .stream()
                .map(converter::toResponseDTO)
                .collect(Collectors.toList());
    }
}
