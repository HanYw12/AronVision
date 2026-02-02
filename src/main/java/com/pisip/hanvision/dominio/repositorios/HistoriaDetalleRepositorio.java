package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;

public interface HistoriaDetalleRepositorio {
    Optional<HistoriaDetalle> buscarPorId(Long id);

    List<HistoriaDetalle> listar();

    HistoriaDetalle guardar(HistoriaDetalle detalle);

    // void eliminarPorId(Long id);

    // boolean existePorId(Long id);
}