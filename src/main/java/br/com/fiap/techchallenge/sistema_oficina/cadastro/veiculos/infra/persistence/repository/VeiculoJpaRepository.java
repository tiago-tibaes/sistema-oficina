package br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.repository;

import br.com.fiap.techchallenge.sistema_oficina.cadastro.veiculos.infra.persistence.entity.VeiculoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VeiculoJpaRepository extends JpaRepository<VeiculoJpaEntity, UUID> {

    @Transactional(readOnly = true)
    @Query("SELECT v FROM VeiculoJpaEntity v WHERE v.placa = :placa AND v.dtExclusao IS NULL")
    Optional<VeiculoJpaEntity> findByPlaca(String placa);

    @Transactional(readOnly = true)
    @Query("SELECT v FROM VeiculoJpaEntity v WHERE v.id = :id AND v.dtExclusao IS NULL")
    Optional<VeiculoJpaEntity> findByIdAndDtExclusaoIsNull(UUID id);

    @Transactional(readOnly = true)
    @Query("SELECT v FROM VeiculoJpaEntity v WHERE v.dtExclusao IS NULL")
    List<VeiculoJpaEntity> findAllByDtExclusaoIsNull();

    @Transactional(readOnly = true)
    @Query("SELECT v FROM VeiculoJpaEntity v WHERE v.cliente.id = :clienteId AND v.dtExclusao IS NULL")
    List<VeiculoJpaEntity> findByClienteIdAndDtExclusaoIsNull(UUID clienteId);
}
