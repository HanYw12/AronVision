package com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.CrearHistoriaDetalleCasoUso;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;

public class CrearHistoriaDetalleCasoUsoImpl implements CrearHistoriaDetalleCasoUso {

    private final HistoriaDetalleRepositorio repo;

    public CrearHistoriaDetalleCasoUsoImpl(HistoriaDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public HistoriaDetalle ejecutar(HistoriaDetalle d) {
        return repo.guardar(d);
    }
}