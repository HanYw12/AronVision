package com.uisrael.embutidos.infraestructura.respositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.embutidos.infraestructura.presistencia.jpa.ProductoInsumoJpa;

public interface ProductoInsumoJpaRepositorio extends JpaRepository<ProductoInsumoJpa, Long> {

}