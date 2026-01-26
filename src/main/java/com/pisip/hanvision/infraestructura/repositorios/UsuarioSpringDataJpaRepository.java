package com.pisip.hanvision.infraestructura.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.UsuarioJpa;

public interface UsuarioSpringDataJpaRepository extends JpaRepository<UsuarioJpa, Long> {
	Optional<UsuarioJpa> findByUsername(String username);
}