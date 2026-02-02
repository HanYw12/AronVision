package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.UserRole;

public interface UserRoleRepositorio {
    Optional<UserRole> buscarPorId(Long id);

    List<UserRole> listar();

    UserRole guardar(UserRole userRole);

    // void eliminarPorId(Long id);

    // boolean existePorId(Long id);
}