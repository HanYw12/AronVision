package com.pisip.hanvision.aplicacion.casouso.impl.userrole;

import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.EliminarUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;

public class EliminarUserRoleCasoUsoImpl implements EliminarUserRoleCasoUso {

    private final UserRoleRepositorio repo;

    public EliminarUserRoleCasoUsoImpl(UserRoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("UserRole no encontrado con id: " + id));
        // repo.eliminarPorId(id); cambiar
    }
}