package com.pisip.hanvision.aplicacion.casouso.impl.historia;

import com.pisip.hanvision.aplicacion.casouso.entrada.historia.EliminarHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;

public class EliminarHistoriaCasoUsoImpl implements EliminarHistoriaCasoUso {

    private final HistoriaRepositorio repo;

    public EliminarHistoriaCasoUsoImpl(HistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Historia no encontrada con id: " + id));
        // repo.eliminarPorId(id);
    }
}