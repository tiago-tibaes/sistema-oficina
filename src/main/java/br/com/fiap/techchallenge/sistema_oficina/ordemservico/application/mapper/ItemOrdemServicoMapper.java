package br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.ItemOrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.shared.DomainException;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.valueobjects.TipoItemOS;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.ItemOrdemServicoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ItemOrdemServicoMapper {

    private final PecaRepository pecaRepository;
    private final InsumoRepository insumoRepository;
    private final ServicoRepository servicoRepository;

    public ItemOrdemServicoMapper(PecaRepository pecaRepository,
                                   InsumoRepository insumoRepository,
                                   ServicoRepository servicoRepository) {
        this.pecaRepository = pecaRepository;
        this.insumoRepository = insumoRepository;
        this.servicoRepository = servicoRepository;
    }

    public void updateEntity(ItemOrdemServicoJpaEntity entity, ItemOrdemServico item) {
        if (item == null || entity == null) {
            return;
        }

        validarItemExiste(item.getTipoItem(), item.getItemId());

        entity.setTipoItem(item.getTipoItem().name());
        entity.setItemId(item.getItemId());
        entity.setDescricao(item.getDescricao());
        entity.setQuantidade(item.getQuantidade());
        entity.setValorUnitario(item.getValorUnitario());
        entity.setValorTotal(item.getValorTotal());
    }

    public ItemOrdemServicoJpaEntity toNewEntity(ItemOrdemServico item) {
        if (item == null) {
            return null;
        }

        validarItemExiste(item.getTipoItem(), item.getItemId());

        ItemOrdemServicoJpaEntity entity = new ItemOrdemServicoJpaEntity();
        entity.setTipoItem(item.getTipoItem().name());
        entity.setItemId(item.getItemId());
        entity.setDescricao(item.getDescricao());
        entity.setQuantidade(item.getQuantidade());
        entity.setValorUnitario(item.getValorUnitario());
        entity.setValorTotal(item.getValorTotal());
        return entity;
    }

    public ItemOrdemServico toDomain(ItemOrdemServicoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return ItemOrdemServico.reconstituir(
                entity.getId(),
                entity.getOrdemServicoId(),
                TipoItemOS.valueOf(entity.getTipoItem()),
                entity.getItemId(),
                entity.getDescricao(),
                entity.getQuantidade(),
                entity.getValorUnitario()
        );
    }

    private void validarItemExiste(TipoItemOS tipoItem, UUID itemId) {
        switch (tipoItem) {
            case PECA -> pecaRepository.buscarPorId(itemId)
                    .orElseThrow(() -> new DomainException("Peça não encontrada com ID: " + itemId));
            case INSUMO -> insumoRepository.buscarPorId(itemId)
                    .orElseThrow(() -> new DomainException("Insumo não encontrado com ID: " + itemId));
            case SERVICO -> servicoRepository.buscarPorId(itemId)
                    .orElseThrow(() -> new DomainException("Serviço não encontrado com ID: " + itemId));
        }
    }
}

