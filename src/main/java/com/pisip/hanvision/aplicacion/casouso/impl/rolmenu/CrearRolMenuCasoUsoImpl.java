package com.pisip.hanvision.aplicacion.casouso.impl.rolmenu;

import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.CrearRolMenuCasoUso;
import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;

public class CrearRolMenuCasoUsoImpl implements CrearRolMenuCasoUso {

    private final RolMenuRepositorio repo;

    public CrearRolMenuCasoUsoImpl(RolMenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public RolMenu ejecutar(RolMenu rolMenu) {
        return repo.guardar(rolMenu);
    }
}
