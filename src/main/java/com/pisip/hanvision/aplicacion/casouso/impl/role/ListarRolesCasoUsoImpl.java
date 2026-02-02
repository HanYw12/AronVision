package com.pisip.hanvision.aplicacion.casouso.impl.role;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.role.ListarRolesCasoUso;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;

public class ListarRolesCasoUsoImpl implements ListarRolesCasoUso {

    private final RoleRepositorio repo;

    public ListarRolesCasoUsoImpl(RoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<Role> ejecutar() {
        return repo.listar();
    }
}