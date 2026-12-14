package br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.orcamento.infra.persistence.entity.AutorizacaoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AutorizacaoJpaRepository extends JpaRepository<AutorizacaoJpaEntity, UUID> {

    @Query("SELECT a FROM AutorizacaoJpaEntity a WHERE a.orcamento.id = :orcamentoId")
    List<AutorizacaoJpaEntity> findByOrcamentoId(UUID orcamentoId);

    @Query("SELECT a FROM AutorizacaoJpaEntity a WHERE a.cliente.id = :clienteId")
    List<AutorizacaoJpaEntity> findByClienteId(UUID clienteId);
}

