package com.pisip.hanvision.aplicacion.casouso.impl.role;

import com.pisip.hanvision.aplicacion.casouso.entrada.role.ActualizarRoleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;

public class ActualizarRoleCasoUsoImpl implements ActualizarRoleCasoUso {

    private final RoleRepositorio repo;

    public ActualizarRoleCasoUsoImpl(RoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Role ejecutar(Long id, Role cambios) {
        Role existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Role no encontrado con id: " + id));

        existente.setNombre(cambios.getNombre());
        existente.setactivo(cambios.getActivo());

        return repo.guardar(existente);
    }
}