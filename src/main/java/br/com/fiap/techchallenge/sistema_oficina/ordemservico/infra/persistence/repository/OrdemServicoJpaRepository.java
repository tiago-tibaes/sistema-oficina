package br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.ordemservico.infra.persistence.entity.OrdemServicoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrdemServicoJpaRepository extends JpaRepository<OrdemServicoJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.cliente.id = :clienteId")
    List<OrdemServicoJpaEntity> findByClienteId(UUID clienteId);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.veiculo.id = :veiculoId")
    List<OrdemServicoJpaEntity> findByVeiculoId(UUID veiculoId);

    @Transactional(readOnly = true)
    List<OrdemServicoJpaEntity> findByStatus(String status);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.dtExclusao IS NULL")
    List<OrdemServicoJpaEntity> findAllByDtExclusaoIsNull();

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.dtExclusao IS NULL " +
           "AND o.status NOT IN ('FINALIZADA', 'ENTREGUE') " +
           "ORDER BY CASE o.status " +
           "WHEN 'EM_EXECUCAO' THEN 1 " +
           "WHEN 'AGUARDANDO_APROVACAO' THEN 2 " +
           "WHEN 'EM_DIAGNOSTICO' THEN 3 " +
           "ELSE 4 END ASC, o.dtCriacao ASC")
    List<OrdemServicoJpaEntity> findParaListagem();

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.cliente.id = :clienteId AND o.dtExclusao IS NULL")
    List<OrdemServicoJpaEntity> findByClienteIdAndDtExclusaoIsNull(UUID clienteId);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.veiculo.id = :veiculoId AND o.dtExclusao IS NULL")
    List<OrdemServicoJpaEntity> findByVeiculoIdAndDtExclusaoIsNull(UUID veiculoId);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.status = :status AND o.dtExclusao IS NULL")
    List<OrdemServicoJpaEntity> findByStatusAndDtExclusaoIsNull(String status);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.id = :id AND o.dtExclusao IS NULL")
    Optional<OrdemServicoJpaEntity> findByIdAndDtExclusaoIsNull(UUID id);

    @Transactional(readOnly = true)
    @Query("SELECT o FROM OrdemServicoJpaEntity o WHERE o.dtInicioExecucao IS NOT NULL AND o.dtFimExecucao IS NOT NULL AND o.dtExclusao IS NULL")
    List<OrdemServicoJpaEntity> findAllComTempoExecucao();
}

