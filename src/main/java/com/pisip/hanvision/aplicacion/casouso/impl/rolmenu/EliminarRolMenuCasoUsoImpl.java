package com.pisip.hanvision.aplicacion.casouso.impl.rolmenu;

import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.EliminarRolMenuCasoUso;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;

public class EliminarRolMenuCasoUsoImpl implements EliminarRolMenuCasoUso {

    private final RolMenuRepositorio repo;

    public EliminarRolMenuCasoUsoImpl(RolMenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        // repo.eliminarPorId(id);
    }
}
