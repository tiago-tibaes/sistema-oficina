package br.com.fiap.techchallenge.sistema_oficina.orcamento.application.mapper;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.InsumoRepository;
import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.repository.PecaRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.ItemOrcamentoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.OrcamentoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.servicos.domain.repository.ServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ItemOrcamentoMapper {

    private final PecaRepository pecaRepository;
    private final InsumoRepository insumoRepository;
    private final ServicoRepository servicoRepository;

    public ItemOrcamentoMapper(PecaRepository pecaRepository,
                                InsumoRepository insumoRepository,
                                ServicoRepository servicoRepository) {
        this.pecaRepository = pecaRepository;
        this.insumoRepository = insumoRepository;
        this.servicoRepository = servicoRepository;
    }

    public void updateEntity(ItemOrcamentoJpaEntity entity, ItemOrcamento item) {
        if (item == null || entity == null) {
            return;
        }

        validarItemExiste(item.getTipoItem(), item.getItemId());

        OrcamentoJpaEntity orcamentoJpa = new OrcamentoJpaEntity();
        orcamentoJpa.setId(item.getOrcamentoId());

        entity.setTipoItem(item.getTipoItem());
        entity.setItemId(item.getItemId());
        entity.setDescricao(item.getDescricao());
        entity.setQuantidade(item.getQuantidade());
        entity.setValorUnitario(item.getValorUnitario());
        entity.setValorTotal(item.getValorTotal());
        entity.setOrcamento(orcamentoJpa);
    }

    public ItemOrcamentoJpaEntity toNewEntity(ItemOrcamento item) {
        if (item == null) {
            return null;
        }

        validarItemExiste(item.getTipoItem(), item.getItemId());

        ItemOrcamentoJpaEntity entity = new ItemOrcamentoJpaEntity();
        entity.setTipoItem(item.getTipoItem());
        entity.setItemId(item.getItemId());
        entity.setDescricao(item.getDescricao());
        entity.setQuantidade(item.getQuantidade());
        entity.setValorUnitario(item.getValorUnitario());
        entity.setValorTotal(item.getValorTotal());

        OrcamentoJpaEntity orcamentoJpa = new OrcamentoJpaEntity();
        orcamentoJpa.setId(item.getOrcamentoId());
        entity.setOrcamento(orcamentoJpa);

        return entity;
    }

    public ItemOrcamento toDomain(ItemOrcamentoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return ItemOrcamento.reconstituir(
                entity.getId(),
                entity.getOrcamentoId(),
                entity.getTipoItem(),
                entity.getItemId(),
                entity.getDescricao(),
                entity.getQuantidade(),
                entity.getValorUnitario()
        );
    }

    private void validarItemExiste(String tipoItem, UUID itemId) {
        switch (tipoItem.toUpperCase()) {
            case "PECA" -> pecaRepository.buscarPorId(itemId)
                    .orElseThrow(() -> new DomainException("Peça não encontrada com ID: " + itemId));
            case "INSUMO" -> insumoRepository.buscarPorId(itemId)
                    .orElseThrow(() -> new DomainException("Insumo não encontrado com ID: " + itemId));
            case "SERVICO" -> servicoRepository.buscarPorId(itemId)
                    .orElseThrow(() -> new DomainException("Serviço não encontrado com ID: " + itemId));
        }
    }
}

