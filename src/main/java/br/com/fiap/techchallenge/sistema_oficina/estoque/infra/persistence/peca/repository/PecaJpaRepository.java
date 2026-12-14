package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.peca.entity.PecaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PecaJpaRepository extends JpaRepository<PecaJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT p FROM PecaJpaEntity p WHERE p.codigo = :codigo AND p.dtExclusao IS NULL")
    Optional<PecaJpaEntity> findByCodigo(String codigo);

    @Transactional(readOnly = true)
    @Query("SELECT p FROM PecaJpaEntity p WHERE p.id = :id AND p.dtExclusao IS NULL")
    Optional<PecaJpaEntity> findByIdAndDtExclusaoIsNull(UUID id);

    @Transactional(readOnly = true)
    @Query("SELECT p FROM PecaJpaEntity p WHERE p.dtExclusao IS NULL")
    List<PecaJpaEntity> findAllByDtExclusaoIsNull();
}

