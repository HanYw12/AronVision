package com.pisip.hanvision.aplicacion.casouso.impl.menu;

import com.pisip.hanvision.aplicacion.casouso.entrada.menu.BuscarMenuPorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;

public class BuscarMenuPorIdCasoUsoImpl implements BuscarMenuPorIdCasoUso {

    private final MenuRepositorio repo;

    public BuscarMenuPorIdCasoUsoImpl(MenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Menu ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Menu no encontrada con id: " + id));
    }
}
