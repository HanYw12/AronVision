package com.uisrael.embutidos.infraestructura.respositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.presistencia.jpa.OrdenCompraJpa;

public interface OrdenCompraJpaRepositorio extends JpaRepository<OrdenCompraJpa, Long> {

}