package com.pisip.hanvision.infreaestructura.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infreaestructura.persistencia.jpa.UsuarioJpa;

public interface UsuarioSpringDataJpaRepository extends JpaRepository<UsuarioJpa, Long> {
	Optional<UsuarioJpa> findByUsername(String username);
}