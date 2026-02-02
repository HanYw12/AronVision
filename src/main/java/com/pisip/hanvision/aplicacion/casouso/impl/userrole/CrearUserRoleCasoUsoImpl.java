package com.pisip.hanvision.aplicacion.casouso.impl.userrole;

import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.CrearUserRoleCasoUso;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;

public class CrearUserRoleCasoUsoImpl implements CrearUserRoleCasoUso {

    private final UserRoleRepositorio repo;

    public CrearUserRoleCasoUsoImpl(UserRoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public UserRole ejecutar(UserRole ur) {
        return repo.guardar(ur);
    }
}