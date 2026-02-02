package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaJpa;

public interface HistoriaSpringDataJpaRepository extends JpaRepository<HistoriaJpa, Long> {

}
