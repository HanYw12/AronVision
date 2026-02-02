package com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.EliminarHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;

public class EliminarHistoriaDetalleCasoUsoImpl implements EliminarHistoriaDetalleCasoUso {

    private final HistoriaDetalleRepositorio repo;

    public EliminarHistoriaDetalleCasoUsoImpl(HistoriaDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("HistoriaDetalle no encontrado con id: " + id));
        // repo.eliminarPorId(id); cambiar
    }
}