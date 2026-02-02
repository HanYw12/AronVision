package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoHistoriaJpa;

public interface TipoHistoriaSpringDataJpaRepository extends JpaRepository<TipoHistoriaJpa, Long> {

}
