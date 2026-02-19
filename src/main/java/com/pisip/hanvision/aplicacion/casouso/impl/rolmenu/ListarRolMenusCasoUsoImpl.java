package com.pisip.hanvision.aplicacion.casouso.impl.rolmenu;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.ListarRolMenusCasoUso;
import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;

public class ListarRolMenusCasoUsoImpl implements ListarRolMenusCasoUso {

    private final RolMenuRepositorio repo;

    public ListarRolMenusCasoUsoImpl(RolMenuRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<RolMenu> ejecutar() {
        return repo.listar();
    }
}
