package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.ItemOrcamentoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ItemOrcamentoJpaRepository extends JpaRepository<ItemOrcamentoJpaEntity, UUID> {

    @Query("SELECT i FROM ItemOrcamentoJpaEntity i WHERE i.orcamento.id = :orcamentoId")
    List<ItemOrcamentoJpaEntity> findByOrcamentoId(UUID orcamentoId);

    @Modifying
    @Query("DELETE FROM ItemOrcamentoJpaEntity i WHERE i.orcamento.id = :orcamentoId")
    void deleteByOrcamentoId(UUID orcamentoId);
}

