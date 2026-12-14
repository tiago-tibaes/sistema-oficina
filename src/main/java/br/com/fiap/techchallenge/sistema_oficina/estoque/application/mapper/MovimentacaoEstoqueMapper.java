package br.com.fiap.techchallenge.sistema_oficina.estoque.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.models.movimentacao.MovimentacaoEstoque;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.repository.InsumoJpaRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.movimentacao.entity.MovimentacaoEstoqueJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.repository.PecaJpaRepository;
import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MovimentacaoEstoqueMapper {

    private final PecaJpaRepository pecaJpaRepository;
    private final InsumoJpaRepository insumoJpaRepository;

    public MovimentacaoEstoqueMapper(PecaJpaRepository pecaJpaRepository,
                                      InsumoJpaRepository insumoJpaRepository) {
        this.pecaJpaRepository = pecaJpaRepository;
        this.insumoJpaRepository = insumoJpaRepository;
    }

    public void updateEntity(MovimentacaoEstoqueJpaEntity entity, MovimentacaoEstoque movimentacao) {
        if (movimentacao == null || entity == null) {
            return;
        }

        validarItemExiste(movimentacao.getTipoItem(), movimentacao.getItemId());

        entity.setItemId(movimentacao.getItemId());
        entity.setTipoItem(movimentacao.getTipoItem());
        entity.setTipoMovimentacao(movimentacao.getTipoMovimentacao());
        entity.setQuantidade(movimentacao.getQuantidade());
        entity.setQuantidadeAnterior(movimentacao.getQuantidadeAnterior());
        entity.setQuantidadeAtual(movimentacao.getQuantidadeAtual());
        entity.setObservacao(movimentacao.getObservacao());
        entity.setDtMovimentacao(movimentacao.getDtMovimentacao());
    }

    public MovimentacaoEstoqueJpaEntity toNewEntity(MovimentacaoEstoque movimentacao) {
        if (movimentacao == null) {
            return null;
        }

        validarItemExiste(movimentacao.getTipoItem(), movimentacao.getItemId());

        return MovimentacaoEstoqueJpaEntity.builder()
                .itemId(movimentacao.getItemId())
                .tipoItem(movimentacao.getTipoItem())
                .tipoMovimentacao(movimentacao.getTipoMovimentacao())
                .quantidade(movimentacao.getQuantidade())
                .quantidadeAnterior(movimentacao.getQuantidadeAnterior())
                .quantidadeAtual(movimentacao.getQuantidadeAtual())
                .observacao(movimentacao.getObservacao())
                .dtMovimentacao(movimentacao.getDtMovimentacao())
                .build();
    }

    public MovimentacaoEstoque toDomain(MovimentacaoEstoqueJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return MovimentacaoEstoque.reconstituir(
                entity.getId(),
                entity.getItemId(),
                entity.getTipoItem(),
                entity.getTipoMovimentacao(),
                entity.getQuantidade(),
                entity.getQuantidadeAnterior(),
                entity.getQuantidadeAtual(),
                entity.getObservacao(),
                entity.getDtMovimentacao()
        );
    }

    private void validarItemExiste(TipoItem tipoItem, UUID itemId) {
        switch (tipoItem) {
            case PECA -> pecaJpaRepository.findByIdAndDtExclusaoIsNull(itemId)
                    .orElseThrow(() -> new DomainException("Peça não encontrada com ID: " + itemId));
            case INSUMO -> insumoJpaRepository.findByIdAndDtExclusaoIsNull(itemId)
                    .orElseThrow(() -> new DomainException("Insumo não encontrado com ID: " + itemId));
        }
    }
}
