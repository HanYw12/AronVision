package com.uisrael.embutidos.infraestructura.respositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.presistencia.jpa.OrdenCompraDetalleJpa;

public interface OrdenCompraDetalleJpaRepositorio extends JpaRepository<OrdenCompraDetalleJpa, Long> {

}