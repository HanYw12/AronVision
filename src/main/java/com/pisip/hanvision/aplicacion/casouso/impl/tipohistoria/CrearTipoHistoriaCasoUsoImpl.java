package com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.CrearTipoHistoriaCasoUso;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;

public class CrearTipoHistoriaCasoUsoImpl implements CrearTipoHistoriaCasoUso {

    private final TipoHistoriaRepositorio repo;

    public CrearTipoHistoriaCasoUsoImpl(TipoHistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public TipoHistoria ejecutar(TipoHistoria t) {
        return repo.guardar(t);
    }
}