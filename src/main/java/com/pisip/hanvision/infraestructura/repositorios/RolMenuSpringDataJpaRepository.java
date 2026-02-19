package com.pisip.hanvision.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.RolMenuJpa;

public interface RolMenuSpringDataJpaRepository extends JpaRepository<RolMenuJpa, Long> {

    List<RolMenuJpa> findByRol_Id(Long rolId);

    List<RolMenuJpa> findByMenu_Id(Long menuId);

    void deleteByRol_Id(Long rolId);

    // Si preferís por ids directos y no por relación, ajustamos el nombre del
    // método
}