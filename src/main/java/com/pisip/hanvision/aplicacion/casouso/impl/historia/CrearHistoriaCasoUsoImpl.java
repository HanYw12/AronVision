package com.pisip.hanvision.aplicacion.casouso.impl.historia;

import com.pisip.hanvision.aplicacion.casouso.entrada.historia.CrearHistoriaCasoUso;
import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;

public class CrearHistoriaCasoUsoImpl implements CrearHistoriaCasoUso {

    private final HistoriaRepositorio repo;

    public CrearHistoriaCasoUsoImpl(HistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Historia ejecutar(Historia h) {
        return repo.guardar(h);
    }
}