package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.mapper.AutorizacaoMapper;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.mapper.ItemOrcamentoMapper;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.application.mapper.OrcamentoMapper;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Autorizacao;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.ItemOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.models.Orcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.repository.OrcamentoRepository;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.domain.valueobjects.StatusOrcamento;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.AutorizacaoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.ItemOrcamentoJpaEntity;
import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.OrcamentoJpaEntity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Repository
@Primary
public class OrcamentoRepositoryImpl implements OrcamentoRepository {

    private final OrcamentoJpaRepository orcamentoJpaRepository;
    private final ItemOrcamentoJpaRepository itemOrcamentoJpaRepository;
    private final AutorizacaoJpaRepository autorizacaoJpaRepository;
    private final OrcamentoMapper orcamentoMapper;
    private final ItemOrcamentoMapper itemOrcamentoMapper;
    private final AutorizacaoMapper autorizacaoMapper;

    public OrcamentoRepositoryImpl(OrcamentoJpaRepository orcamentoJpaRepository,
                                   ItemOrcamentoJpaRepository itemOrcamentoJpaRepository,
                                   AutorizacaoJpaRepository autorizacaoJpaRepository,
                                   OrcamentoMapper orcamentoMapper,
                                   ItemOrcamentoMapper itemOrcamentoMapper,
                                   AutorizacaoMapper autorizacaoMapper) {
        this.orcamentoJpaRepository = orcamentoJpaRepository;
        this.itemOrcamentoJpaRepository = itemOrcamentoJpaRepository;
        this.autorizacaoJpaRepository = autorizacaoJpaRepository;
        this.orcamentoMapper = orcamentoMapper;
        this.itemOrcamentoMapper = itemOrcamentoMapper;
        this.autorizacaoMapper = autorizacaoMapper;
    }

    @Override
    @Transactional
    public Orcamento salvar(Orcamento orcamento) {
        OrcamentoJpaEntity entity = orcamentoJpaRepository.findById(orcamento.getId())
                .orElseGet(() -> orcamentoMapper.toNewEntity(orcamento));

        orcamentoMapper.updateEntity(entity, orcamento);

        sincronizarItens(entity, orcamento.getItens());

        sincronizarAutorizacoes(entity, orcamento.getAutorizacoes());

        OrcamentoJpaEntity saved = orcamentoJpaRepository.save(entity);
        return toDomainWithRelations(saved);
    }

    private void sincronizarItens(OrcamentoJpaEntity entity, List<ItemOrcamento> itensDomain) {
        if (entity.getItens() == null) {
            entity.setItens(new ArrayList<>());
        }

        Map<UUID, ItemOrcamentoJpaEntity> itensExistentes = entity.getItens().stream()
                .collect(Collectors.toMap(ItemOrcamentoJpaEntity::getId, i -> i));

        Set<UUID> idsDomain = itensDomain.stream()
                .map(ItemOrcamento::getId)
                .collect(Collectors.toSet());

        entity.getItens().removeIf(item -> !idsDomain.contains(item.getId()));

        for (ItemOrcamento itemDomain : itensDomain) {
            ItemOrcamentoJpaEntity itemEntity = itensExistentes.get(itemDomain.getId());

            if (itemEntity != null) {
                itemOrcamentoMapper.updateEntity(itemEntity, itemDomain);
            } else {
                ItemOrcamentoJpaEntity novoItem = itemOrcamentoMapper.toNewEntity(itemDomain);
                novoItem.setOrcamento(entity);
                entity.getItens().add(novoItem);
            }
        }
    }

    private void sincronizarAutorizacoes(OrcamentoJpaEntity entity, List<Autorizacao> autorizacoesDomain) {
        if (entity.getAutorizacoes() == null) {
            entity.setAutorizacoes(new ArrayList<>());
        }

        Set<UUID> idsExistentes = entity.getAutorizacoes().stream()
                .map(AutorizacaoJpaEntity::getId)
                .collect(Collectors.toSet());

        for (Autorizacao autDomain : autorizacoesDomain) {
            if (!idsExistentes.contains(autDomain.getId())) {
                AutorizacaoJpaEntity novaAut = autorizacaoMapper.toNewEntity(autDomain);
                novaAut.setOrcamento(entity);
                entity.getAutorizacoes().add(novaAut);
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Orcamento> buscarPorId(UUID id) {
        return orcamentoJpaRepository.findById(id)
                .map(this::toDomainWithRelations);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Orcamento> buscarPorOrdemServicoId(UUID ordemServicoId) {
        return orcamentoJpaRepository.findByOrdemServicoId(ordemServicoId)
                .map(this::toDomainWithRelations);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Orcamento> buscarPorClienteId(UUID clienteId) {
        return orcamentoJpaRepository.findByClienteId(clienteId).stream()
                .map(this::toDomainWithRelations)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Orcamento> listarTodos() {
        return orcamentoJpaRepository.findAll().stream()
                .map(this::toDomainWithRelations)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Orcamento> buscarAguardandoAprovacao() {
        return orcamentoJpaRepository.findByStatus(StatusOrcamento.ENVIADO.name()).stream()
                .map(this::toDomainWithRelations)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deletar(UUID id) {
        orcamentoJpaRepository.deleteById(id);
    }

    @Override
    @Transactional
    public ItemOrcamento salvarItem(ItemOrcamento item) {
        ItemOrcamentoJpaEntity entity = itemOrcamentoJpaRepository.findById(item.getId())
                .orElseGet(() -> itemOrcamentoMapper.toNewEntity(item));

        itemOrcamentoMapper.updateEntity(entity, item);

        ItemOrcamentoJpaEntity saved = itemOrcamentoJpaRepository.save(entity);
        return itemOrcamentoMapper.toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemOrcamento> buscarItensPorOrcamentoId(UUID orcamentoId) {
        return itemOrcamentoJpaRepository.findByOrcamentoId(orcamentoId).stream()
                .map(itemOrcamentoMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deletarItem(UUID itemId) {
        itemOrcamentoJpaRepository.deleteById(itemId);
    }

    @Override
    @Transactional
    public Autorizacao salvarAutorizacao(Autorizacao autorizacao) {
        AutorizacaoJpaEntity entity = autorizacaoJpaRepository.findById(autorizacao.getId())
                .orElseGet(() -> autorizacaoMapper.toNewEntity(autorizacao));

        autorizacaoMapper.updateEntity(entity, autorizacao);
        AutorizacaoJpaEntity saved = autorizacaoJpaRepository.save(entity);
        return autorizacaoMapper.toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Autorizacao> buscarAutorizacoesPorOrcamentoId(UUID orcamentoId) {
        return autorizacaoJpaRepository.findByOrcamentoId(orcamentoId).stream()
                .map(autorizacaoMapper::toDomain)
                .collect(Collectors.toList());
    }

    private Orcamento toDomainWithRelations(OrcamentoJpaEntity entity) {
        List<ItemOrcamento> itens = buscarItensPorOrcamentoId(entity.getId());
        List<Autorizacao> autorizacoes = buscarAutorizacoesPorOrcamentoId(entity.getId());

        return orcamentoMapper.toDomain(entity, itens, autorizacoes);
    }
}

