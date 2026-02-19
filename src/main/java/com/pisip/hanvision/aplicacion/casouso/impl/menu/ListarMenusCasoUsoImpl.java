package com.pisip.hanvision.aplicacion.casouso.impl.menu;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.menu.ListarMenusCasoUso;
import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;

public class ListarMenusCasoUsoImpl implements ListarMenusCasoUso {

    private final MenuRepositorio repo;

    public ListarMenusCasoUsoImpl(MenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<Menu> ejecutar() {
        return repo.listar();
    }
}
