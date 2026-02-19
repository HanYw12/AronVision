package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.MenuJpa;

public interface MenuSpringDataJpaRepository extends JpaRepository<MenuJpa, Long> {

}
