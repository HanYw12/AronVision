package com.pisip.hanvision.aplicacion.casouso.impl.historia;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.historia.ListarHistoriasCasoUso;
import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;

public class ListarHistoriasCasoUsoImpl implements ListarHistoriasCasoUso {

    private final HistoriaRepositorio repo;

    public ListarHistoriasCasoUsoImpl(HistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<Historia> ejecutar() {
        return repo.listar();
    }
}
