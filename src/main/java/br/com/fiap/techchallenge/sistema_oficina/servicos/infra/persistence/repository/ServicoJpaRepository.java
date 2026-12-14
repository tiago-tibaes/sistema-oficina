package br.com.fiap.techchallenge.sistema_oficina.servicos.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.servicos.infra.persistence.entity.ServicoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServicoJpaRepository extends JpaRepository<ServicoJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT s FROM ServicoJpaEntity s WHERE s.nome = :nome AND s.dtExclusao IS NULL")
    Optional<ServicoJpaEntity> findByNome(String nome);

    @Transactional(readOnly = true)
    @Query("SELECT s FROM ServicoJpaEntity s WHERE s.categoria = :categoria AND s.dtExclusao IS NULL")
    List<ServicoJpaEntity> findByCategoria(String categoria);

    @Transactional(readOnly = true)
    @Query("SELECT s FROM ServicoJpaEntity s WHERE s.id = :id AND s.dtExclusao IS NULL")
    Optional<ServicoJpaEntity> findByIdAndDtExclusaoIsNull(UUID id);

    @Transactional(readOnly = true)
    @Query("SELECT s FROM ServicoJpaEntity s WHERE s.dtExclusao IS NULL")
    List<ServicoJpaEntity> findAllByDtExclusaoIsNull();
}
