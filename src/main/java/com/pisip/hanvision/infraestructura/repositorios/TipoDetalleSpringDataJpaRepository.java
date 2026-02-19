package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoDetalleJpa;

public interface TipoDetalleSpringDataJpaRepository extends JpaRepository<TipoDetalleJpa, Long> {

}
