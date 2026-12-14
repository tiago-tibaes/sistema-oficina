package br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.repository;

import br.com.fiap.techchallenge.sistema_oficina.estoque.infra.persistence.insumo.entity.InsumoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface InsumoJpaRepository extends JpaRepository<InsumoJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT i FROM InsumoJpaEntity i WHERE i.codigo = :codigo AND i.dtExclusao IS NULL")
    Optional<InsumoJpaEntity> findByCodigo(String codigo);

    @Transactional(readOnly = true)
    @Query("SELECT i FROM InsumoJpaEntity i WHERE i.id = :id AND i.dtExclusao IS NULL")
    Optional<InsumoJpaEntity> findByIdAndDtExclusaoIsNull(UUID id);

    @Transactional(readOnly = true)
    @Query("SELECT i FROM InsumoJpaEntity i WHERE i.dtExclusao IS NULL")
    List<InsumoJpaEntity> findAllByDtExclusaoIsNull();
}

