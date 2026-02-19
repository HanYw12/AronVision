package com.pisip.hanvision.aplicacion.casouso.impl.menu;

import com.pisip.hanvision.aplicacion.casouso.entrada.menu.CrearMenuCasoUso;
import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;

public class CrearMenuCasoUsoImpl implements CrearMenuCasoUso {

    private final MenuRepositorio repo;

    public CrearMenuCasoUsoImpl(MenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Menu ejecutar(Menu menu) {
        return repo.guardar(menu);
    }
}
