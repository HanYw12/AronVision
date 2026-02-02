package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;

public interface TipoDetalleRepositorio {
    Optional<TipoDetalle> buscarPorId(Long id);

    List<TipoDetalle> listar();

    TipoDetalle guardar(TipoDetalle tipo);

    // void eliminarPorId(Long id);

    // boolean existePorId(Long id);
}