package com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.ListarTipoHistoriasCasoUso;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;

public class ListarTipoHistoriasCasoUsoImpl implements ListarTipoHistoriasCasoUso {

    private final TipoHistoriaRepositorio repo;

    public ListarTipoHistoriasCasoUsoImpl(TipoHistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<TipoHistoria> ejecutar() {
        return repo.listar();
    }
}
