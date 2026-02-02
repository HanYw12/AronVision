package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Historia;

public interface HistoriaRepositorio {
    Optional<Historia> buscarPorId(Long id);

    List<Historia> listar();

    Historia guardar(Historia historia);
    // void eliminarPorId(Long id);
    // boolean existePorId(Long id);
}