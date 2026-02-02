package com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.CrearTipoDetalleCasoUso;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;

public class CrearTipoDetalleCasoUsoImpl implements CrearTipoDetalleCasoUso {

    private final TipoDetalleRepositorio repo;

    public CrearTipoDetalleCasoUsoImpl(TipoDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public TipoDetalle ejecutar(TipoDetalle t) {
        return repo.guardar(t);
    }
}