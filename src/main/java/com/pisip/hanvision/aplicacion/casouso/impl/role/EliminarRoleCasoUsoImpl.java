package com.pisip.hanvision.aplicacion.casouso.impl.role;

import com.pisip.hanvision.aplicacion.casouso.entrada.role.EliminarRoleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;

public class EliminarRoleCasoUsoImpl implements EliminarRoleCasoUso {

    private final RoleRepositorio repo;

    public EliminarRoleCasoUsoImpl(RoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Role no encontrado con id: " + id));
        repo.eliminarPorId(id);
    }
}