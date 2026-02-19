package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Menu;

public interface MenuRepositorio {

    Optional<Menu> buscarPorId(Long id);

    List<Menu> listar();

    Menu guardar(Menu menu);

    // opcionales según tu necesidad
    // void eliminarPorId(Long id);
    // boolean existePorId(Long id);
}