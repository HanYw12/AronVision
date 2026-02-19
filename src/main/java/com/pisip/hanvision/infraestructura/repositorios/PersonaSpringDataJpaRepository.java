package com.pisip.hanvision.infraestructura.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.PersonaJpa;

public interface PersonaSpringDataJpaRepository extends JpaRepository<PersonaJpa, Long> {
    List<PersonaJpa> findByNombresContaining(String rolId);

    List<PersonaJpa> findByCedula(String cedula);
}
