package br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.clientes.infra.persistence.entity.ClienteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT c FROM ClienteJpaEntity c WHERE c.cpf = :cpf AND c.dtExclusao IS NULL")
    Optional<ClienteJpaEntity> findByCpf(String cpf);

    @Transactional(readOnly = true)
    @Query("SELECT c FROM ClienteJpaEntity c WHERE c.email = :email AND c.dtExclusao IS NULL")
    Optional<ClienteJpaEntity> findByEmail(String email);

    @Transactional(readOnly = true)
    @Query("SELECT c FROM ClienteJpaEntity c WHERE c.id = :id AND c.dtExclusao IS NULL")
    Optional<ClienteJpaEntity> findByIdAndDtExclusaoIsNull(UUID id);

    @Transactional(readOnly = true)
    @Query("SELECT c FROM ClienteJpaEntity c WHERE c.dtExclusao IS NULL")
    List<ClienteJpaEntity> findAllByDtExclusaoIsNull();
}
