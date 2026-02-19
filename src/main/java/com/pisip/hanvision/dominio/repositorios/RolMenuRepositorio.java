package com.pisip.hanvision.dominio.repositorios;

import java.util.List;

import com.pisip.hanvision.dominio.entidades.RolMenu;

public interface RolMenuRepositorio {

    List<RolMenu> buscarPorId(Long id);

    List<RolMenu> listar();

    RolMenu guardar(RolMenu rolMenu);

    // opcional
    // boolean existe(RolMenuId id);
}