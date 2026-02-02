package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.EstudiosProfesionalesJpa;

public interface EstudiosProfesionalesSpringDataJpaRepository extends JpaRepository<EstudiosProfesionalesJpa, Long> {

}
