package com.pisip.hanvision.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pisip.hanvision.infraestructura.persistencia.jpa.UserRoleJpa;

public interface UserRoleSpringDataJpaRepository extends JpaRepository<UserRoleJpa, Long> {

}
