package com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.EliminarTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;

public class EliminarTipoHistoriaCasoUsoImpl implements EliminarTipoHistoriaCasoUso {

    private final TipoHistoriaRepositorio repo;

    public EliminarTipoHistoriaCasoUsoImpl(TipoHistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("TipoHistoria no encontrado con id: " + id));
        // repo.eliminarPorId(id); cambiar
    }
}
