package com.pisip.hanvision.dominio.repositorios;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;

public interface RoleRepositorio {
    Optional<Role> buscarPorId(Long id);

    List<Role> listar();

    Role guardar(Role role);

    void eliminarPorId(Long id);

    boolean existePorId(Long id);
}