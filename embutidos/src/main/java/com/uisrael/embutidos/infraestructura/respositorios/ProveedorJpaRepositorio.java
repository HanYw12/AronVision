package com.uisrael.embutidos.infraestructura.respositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.presistencia.jpa.ProveedorJpa;

public interface ProveedorJpaRepositorio extends JpaRepository<ProveedorJpa, Long> {

}