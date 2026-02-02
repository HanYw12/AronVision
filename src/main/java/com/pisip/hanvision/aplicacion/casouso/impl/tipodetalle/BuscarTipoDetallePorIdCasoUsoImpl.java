package com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.BuscarTipoDetallePorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;

public class BuscarTipoDetallePorIdCasoUsoImpl implements BuscarTipoDetallePorIdCasoUso {

    private final TipoDetalleRepositorio repo;

    public BuscarTipoDetallePorIdCasoUsoImpl(TipoDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public TipoDetalle ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("TipoDetalle no encontrado con id: " + id));
    }
}
