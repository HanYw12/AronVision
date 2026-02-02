package com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle;

import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.ActualizarHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;

public class ActualizarHistoriaDetalleCasoUsoImpl implements ActualizarHistoriaDetalleCasoUso {

    private final HistoriaDetalleRepositorio repo;

    public ActualizarHistoriaDetalleCasoUsoImpl(HistoriaDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public HistoriaDetalle ejecutar(Long id, HistoriaDetalle cambios) {
        HistoriaDetalle existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("HistoriaDetalle no encontrado con id: " + id));

        existente.setHistoria(cambios.getHistoria());
        existente.setTipoDetalle(cambios.getTipoDetalle());
        // existente.setValorTexto(cambios.getValorTexto());  cambiar
        // existente.setValorNumero(cambios.getValorNumero());
        // existente.setValorFecha(cambios.getValorFecha());
        // existente.setValorBool(cambios.getValorBool());
        // existente.setValorJson(cambios.getValorJson());

        return repo.guardar(existente);
    }
}
