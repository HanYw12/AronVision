package com.pisip.hanvision.aplicacion.casouso.impl.role;

import com.pisip.hanvision.aplicacion.casouso.entrada.role.CrearRoleCasoUso;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;

public class CrearRoleCasoUsoImpl implements CrearRoleCasoUso {

    private final RoleRepositorio repo;

    public CrearRoleCasoUsoImpl(RoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Role ejecutar(Role role) {
        return repo.guardar(role);
    }
}
