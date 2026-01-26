package com.uisrael.embutidos.infraestructura.respositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.presistencia.jpa.AlmacenJpa;

public interface AlmacenJpaRepositorio extends JpaRepository<AlmacenJpa, Long> {

}
