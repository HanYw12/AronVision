package com.pisip.hanvision.aplicacion.casouso.impl.userrole;

import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.ActualizarUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;

public class ActualizarUserRoleCasoUsoImpl implements ActualizarUserRoleCasoUso {

    private final UserRoleRepositorio repo;

    public ActualizarUserRoleCasoUsoImpl(UserRoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public UserRole ejecutar(Long id, UserRole cambios) {
        UserRole existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("UserRole no encontrado con id: " + id));

        // merge
        existente.setUsuario(cambios.getUsuario());
        existente.setRole(cambios.getRole());
        // existente.setActivo(cambios.getActivo()); cambiar

        return repo.guardar(existente);
    }
}