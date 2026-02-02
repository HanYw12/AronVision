package com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.ActualizarTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;

public class ActualizarTipoDetalleCasoUsoImpl implements ActualizarTipoDetalleCasoUso {

    private final TipoDetalleRepositorio repo;

    public ActualizarTipoDetalleCasoUsoImpl(TipoDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public TipoDetalle ejecutar(Long id, TipoDetalle cambios) {
        TipoDetalle existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("TipoDetalle no encontrado con id: " + id));

        existente.setCodigo(cambios.getCodigo());
        // existente.setDescripcion(cambios.getDescripcion());

        return repo.guardar(existente);
    }
}