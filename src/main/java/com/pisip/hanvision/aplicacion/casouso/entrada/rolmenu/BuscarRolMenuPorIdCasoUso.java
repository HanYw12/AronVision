package com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu;

import java.util.List;

import com.pisip.hanvision.dominio.entidades.RolMenu;

public interface BuscarRolMenuPorIdCasoUso {
    List<RolMenu> ejecutar(Long id);
}
