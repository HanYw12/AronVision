package com.pisip.hanvision.aplicacion.casouso.impl.rolmenu;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.BuscarRolMenuPorIdCasoUso;
import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;

public class BuscarRolMenuPorIdCasoUsoImpl implements BuscarRolMenuPorIdCasoUso {

    private final RolMenuRepositorio repo;

    public BuscarRolMenuPorIdCasoUsoImpl(RolMenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<RolMenu> ejecutar(Long id) {
        return repo.buscarPorId(id);
    }
}
