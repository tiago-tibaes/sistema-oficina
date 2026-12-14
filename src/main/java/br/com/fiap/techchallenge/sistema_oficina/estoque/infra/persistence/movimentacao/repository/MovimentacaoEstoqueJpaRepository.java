package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.movimentacao.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.domain.valueobjects.TipoItem;
import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.movimentacao.entity.MovimentacaoEstoqueJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface MovimentacaoEstoqueJpaRepository extends JpaRepository<MovimentacaoEstoqueJpaEntity, UUID> {

    @Transactional(readOnly = true)
    List<MovimentacaoEstoqueJpaEntity> findByItemIdAndTipoItemOrderByDtMovimentacaoDesc(UUID itemId, TipoItem tipoItem);

    @Transactional(readOnly = true)
    List<MovimentacaoEstoqueJpaEntity> findAllByOrderByDtMovimentacaoDesc();
}

