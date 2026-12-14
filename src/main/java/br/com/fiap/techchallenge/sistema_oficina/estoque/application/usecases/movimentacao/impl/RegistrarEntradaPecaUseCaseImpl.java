package br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.impl;

import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueRequestDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.dtos.movimentacao.MovimentacaoEstoqueResponseDTO;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.RegistrarEntradaPecaUseCase;
import br.com.fiap.techchallenge.sistema_oficina.estoque.application.usecases.movimentacao.shared.MovimentacaoConverter;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao.MovimentacaoEstoque;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.peca.Peca;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared.PecaNotFoundException;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.MovimentacaoEstoqueRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrarEntradaPecaUseCaseImpl implements RegistrarEntradaPecaUseCase {

    private final PecaRepository pecaRepository;
    private final MovimentacaoEstoqueRepository movimentacaoRepository;
    private final MovimentacaoConverter converter;

    public RegistrarEntradaPecaUseCaseImpl(PecaRepository pecaRepository,
                                            MovimentacaoEstoqueRepository movimentacaoRepository,
                                            MovimentacaoConverter converter) {
        this.pecaRepository = pecaRepository;
        this.movimentacaoRepository = movimentacaoRepository;
        this.converter = converter;
    }

    @Override
    @Transactional
    public MovimentacaoEstoqueResponseDTO execute(MovimentacaoEstoqueRequestDTO request) {
        Peca peca = pecaRepository.buscarPorId(request.itemId())
                .orElseThrow(() -> new PecaNotFoundException("Peça não encontrada com id: " + request.itemId()));

        Integer quantidadeAnterior = peca.getQuantidadeEmEstoque();

        MovimentacaoEstoque movimentacao = MovimentacaoEstoque.registrarEntrada(
                peca.getId(),
                TipoItem.PECA,
                request.quantidade(),
                quantidadeAnterior,
                request.observacao()
        );

        peca.adicionarEstoque(request.quantidade());
        pecaRepository.salvar(peca);

        MovimentacaoEstoque movimentacaoSalva = movimentacaoRepository.salvar(movimentacao);

        return converter.toResponseDTO(movimentacaoSalva);
    }
}
