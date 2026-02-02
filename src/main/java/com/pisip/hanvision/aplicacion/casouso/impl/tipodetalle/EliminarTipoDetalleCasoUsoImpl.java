package com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.EliminarTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;

public class EliminarTipoDetalleCasoUsoImpl implements EliminarTipoDetalleCasoUso {

    private final TipoDetalleRepositorio repo;

    public EliminarTipoDetalleCasoUsoImpl(TipoDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("TipoDetalle no encontrado con id: " + id));
        // repo.eliminarPorId(id); cambiar
    }
}
