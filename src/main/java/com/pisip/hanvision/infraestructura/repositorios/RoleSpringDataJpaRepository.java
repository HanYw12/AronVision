package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;

public interface RoleSpringDataJpaRepository extends JpaRepository<RoleJpa, Long> {

}
