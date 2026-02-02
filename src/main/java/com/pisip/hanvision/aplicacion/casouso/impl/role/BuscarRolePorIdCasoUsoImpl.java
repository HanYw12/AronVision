package com.pisip.hanvision.aplicacion.casouso.impl.role;

import com.pisip.hanvision.aplicacion.casouso.entrada.role.BuscarRolePorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;

public class BuscarRolePorIdCasoUsoImpl implements BuscarRolePorIdCasoUso {

    private final RoleRepositorio repo;

    public BuscarRolePorIdCasoUsoImpl(RoleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Role ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Role no encontrado con id: " + id));
    }
}