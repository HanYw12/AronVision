package com.pisip.hanvision.infraestructura.repositorios;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;

public interface RolSpringDataJpaRepository extends JpaRepository<RoleJpa, Long> {

    Optional<RoleJpa> findByNombre(String nombre);

    List<RoleJpa> findAllByNombreIn(Collection<String> nombres);
}