package br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.ItemOrdemServicoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ItemOrdemServicoJpaRepository extends JpaRepository<ItemOrdemServicoJpaEntity, UUID> {

    @Query("SELECT i FROM ItemOrdemServicoJpaEntity i WHERE i.ordemServico.id = :ordemServicoId")
    List<ItemOrdemServicoJpaEntity> findByOrdemServicoId(UUID ordemServicoId);

    @Modifying
    @Query("DELETE FROM ItemOrdemServicoJpaEntity i WHERE i.ordemServico.id = :ordemServicoId")
    void deleteByOrdemServicoId(UUID ordemServicoId);
}

