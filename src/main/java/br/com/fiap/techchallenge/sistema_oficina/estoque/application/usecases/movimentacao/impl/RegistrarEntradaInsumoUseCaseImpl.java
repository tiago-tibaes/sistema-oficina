package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.RegistrarEntradaInsumoUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.shared.MovimentacaoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.insumo.Insumo;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao.MovimentacaoEstoque;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.InsumoNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.MovimentacaoEstoqueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrarEntradaInsumoUseCaseImpl implements RegistrarEntradaInsumoUseCase {

    private final InsumoRepository insumoRepository;
    private final MovimentacaoEstoqueRepository movimentacaoRepository;
    private final MovimentacaoConverter converter;

    public RegistrarEntradaInsumoUseCaseImpl(InsumoRepository insumoRepository,
                                              MovimentacaoEstoqueRepository movimentacaoRepository,
                                              MovimentacaoConverter converter) {
        this.insumoRepository = insumoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public MovimentacaoEstoqueResponseDTO execute(MovimentacaoEstoqueRequestDTO request) {
        Insumo insumo = insumoRepository.buscarPorId(request.itemId())
                .orElseThrow(() -> new InsumoNotFoundException("Insumo não encontrado com id: " + request.itemId()));

        Integer quantidadeAnterior = insumo.getQuantidadeEmEstoque();

        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.registrarEntrada(
                insumo.getId(),
                TipoItem.INSUMO,
                request.quantidade(),
                quantidadeAnterior,
                request.observacao()
        );

        insumo.adicionarEstoque(request.quantidade());
        insumoRepository.salvar(insumo);

        MovimentacaoEstoque movimentacaoSalva = movimentacaoRepository.salvar(movimentacao);

        return converter.toResponseDTO(movimentacaoSalva);
    }
}
