package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.OrcamentoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrcamentoJpaRepository extends JpaRepository<OrcamentoJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrcamentoJpaEntity o WHERE o.ordemServico.id = :ordemServicoId")
    Optional<OrcamentoJpaEntity> findByOrdemServicoId(UUID ordemServicoId);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrcamentoJpaEntity o WHERE o.cliente.id = :clienteId")
    List<OrcamentoJpaEntity> findByClienteId(UUID clienteId);

    @Transactional(readOnly = true)
    List<OrcamentoJpaEntity> findByStatus(String status);
}

