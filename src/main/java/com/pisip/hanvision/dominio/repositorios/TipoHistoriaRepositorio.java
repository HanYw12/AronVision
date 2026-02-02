package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.TipoHistoria;

public interface TipoHistoriaRepositorio {
    Optional<TipoHistoria> buscarPorId(Long id);

    List<TipoHistoria> listar();

    TipoHistoria guardar(TipoHistoria tipo);
    // void eliminarPorId(Long id);
    // boolean existePorId(Long id);
}