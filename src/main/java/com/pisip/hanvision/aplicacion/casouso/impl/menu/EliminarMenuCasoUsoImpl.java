package com.pisip.hanvision.aplicacion.casouso.impl.menu;

import com.pisip.hanvision.aplicacion.casouso.entrada.menu.EliminarMenuCasoUso;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;

public class EliminarMenuCasoUsoImpl implements EliminarMenuCasoUso {

    private final MenuRepositorio repo;

    public EliminarMenuCasoUsoImpl(MenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        // repo.eliminarPorId(id);
    }
}
