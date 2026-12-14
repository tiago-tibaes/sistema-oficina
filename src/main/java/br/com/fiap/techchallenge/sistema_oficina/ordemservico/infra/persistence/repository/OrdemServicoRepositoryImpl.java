package br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.ItemOrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.models.OrdemServico;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.domain.repository.OrdemServicoRepository;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.mapper.OrdemServicoMapper;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.application.mapper.ItemOrdemServicoMapper;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.OrdemServicoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.ItemOrdemServicoJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Repository
@Primary
public class OrdemServicoRepositoryImpl implements OrdemServicoRepository {

    private final OrdemServicoJpaRepository jpaRepository;
    private final ItemOrdemServicoJpaRepository itemJpaRepository;
    private final OrdemServicoMapper mapper;
    private final ItemOrdemServicoMapper itemMapper;

    public OrdemServicoRepositoryImpl(OrdemServicoJpaRepository jpaRepository,
                                      ItemOrdemServicoJpaRepository itemJpaRepository,
                                      OrdemServicoMapper mapper,
                                      ItemOrdemServicoMapper itemMapper) {
        this.jpaRepository = jpaRepository;
        this.itemJpaRepository = itemJpaRepository;
        this.mapper = mapper;
        this.itemMapper = itemMapper;
    }

    @Override
    @Transactional
    public OrdemServico salvar(OrdemServico ordemServico) {
        OrdemServicoJpaEntity entity = jpaRepository.findById(ordemServico.getId())
                .orElseGet(() -> mapper.toNewEntity(ordemServico));

        mapper.updateEntity(entity, ordemServico);

        sincronizarItens(entity, ordemServico.getItens());

        OrdemServicoJpaEntity saved = jpaRepository.save(entity);
        return toDomainComItens(saved);
    }

    private void sincronizarItens(OrdemServicoJpaEntity entity, List<ItemOrdemServico> itensDomain) {
        
        if (entity.getItens() == null) {
            entity.setItens(new ArrayList<>());
        }

        Map<UUID, ItemOrdemServicoJpaEntity> itensExistentes = entity.getItens().stream()
                .collect(Collectors.toMap(ItemOrdemServicoJpaEntity::getId, i -> i));

        Set<UUID> idsDomain = itensDomain.stream()
                .map(ItemOrdemServico::getId)
                .collect(Collectors.toSet());

        entity.getItens().removeIf(item -> !idsDomain.contains(item.getId()));

        for (ItemOrdemServico itemDomain : itensDomain) {
            ItemOrdemServicoJpaEntity itemEntity = itensExistentes.get(itemDomain.getId());

            if (itemEntity != null) {
                
                itemMapper.updateEntity(itemEntity, itemDomain);
            } else {
                
                ItemOrdemServicoJpaEntity novoItem = itemMapper.toNewEntity(itemDomain);
                novoItem.setOrdemServico(entity);
                entity.getItens().add(novoItem);
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrdemServico> buscarPorId(UUID id) {
        return jpaRepository.findByIdAndDtExclusaoIsNull(id)
                .map(this::toDomainComItens);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdemServico> listarTodas() {
        return jpaRepository.findParaListagem().stream()
                .map(this::toDomainComItens)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdemServico> buscarPorClienteId(UUID clienteId) {
        return jpaRepository.findByClienteIdAndDtExclusaoIsNull(clienteId).stream()
                .map(this::toDomainComItens)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdemServico> buscarPorVeiculoId(UUID veiculoId) {
        return jpaRepository.findByVeiculoIdAndDtExclusaoIsNull(veiculoId).stream()
                .map(this::toDomainComItens)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdemServico> buscarPorStatus(String status) {
        return jpaRepository.findByStatusAndDtExclusaoIsNull(status).stream()
                .map(this::toDomainComItens)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deletar(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    @Transactional
    public ItemOrdemServico salvarItem(ItemOrdemServico item) {
        ItemOrdemServicoJpaEntity entity = itemJpaRepository.findById(item.getId())
                .orElseGet(() -> itemMapper.toNewEntity(item));

        itemMapper.updateEntity(entity, item);
        ItemOrdemServicoJpaEntity saved = itemJpaRepository.save(entity);
        return itemMapper.toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemOrdemServico> buscarItensPorOrdemServicoId(UUID ordemServicoId) {
        return itemJpaRepository.findByOrdemServicoId(ordemServicoId).stream()
                .map(itemMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deletarItem(UUID itemId) {
        itemJpaRepository.deleteById(itemId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdemServico> buscarOrdensComTempoExecucao() {
        return jpaRepository.findAllComTempoExecucao().stream()
                .map(this::toDomainComItens)
                .collect(Collectors.toList());
    }

    private OrdemServico toDomainComItens(OrdemServicoJpaEntity entity) {
        List<ItemOrdemServico> itens = itemJpaRepository.findByOrdemServicoId(entity.getId())
                .stream()
                .map(itemMapper::toDomain)
                .collect(Collectors.toList());

        return OrdemServico.reconstituir(
                entity.getId(),
                entity.getClienteId(),
                entity.getVeiculoId(),
                entity.getDescricao(),
                entity.getValorTotal(),
                entity.getStatus(),
                entity.getDtCriacao(),
                entity.getDtAtualizacao(),
                entity.getDtExclusao(),
                entity.getDtInicioExecucao(),
                entity.getDtFimExecucao(),
                itens
        );
    }
}
