package com.pisip.hanvision.aplicacion.casouso.impl.userrole;

import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.BuscarUserRolePorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;

public class BuscarUserRolePorIdCasoUsoImpl implements BuscarUserRolePorIdCasoUso {

    private final UserRoleRepositorio repo;

    public BuscarUserRolePorIdCasoUsoImpl(UserRoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public UserRole ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("UserRole no encontrado con id: " + id));
    }
}