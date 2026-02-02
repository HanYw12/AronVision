package com.pisip.hanvision.aplicacion.casouso.impl.userrole;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.ListarUserRolesCasoUso;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;

public class ListarUserRolesCasoUsoImpl implements ListarUserRolesCasoUso {

    private final UserRoleRepositorio repo;

    public ListarUserRolesCasoUsoImpl(UserRoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<UserRole> ejecutar() {
        return repo.listar();
    }
}