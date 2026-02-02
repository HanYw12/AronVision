package com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.BuscarHistoriaDetallePorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;

public class BuscarHistoriaDetallePorIdCasoUsoImpl implements BuscarHistoriaDetallePorIdCasoUso {

    private final HistoriaDetalleRepositorio repo;

    public BuscarHistoriaDetallePorIdCasoUsoImpl(HistoriaDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public HistoriaDetalle ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("HistoriaDetalle no encontrado con id: " + id));
    }
}
