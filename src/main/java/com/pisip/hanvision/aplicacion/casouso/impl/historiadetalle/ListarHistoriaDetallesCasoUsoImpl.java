package com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.ListarHistoriaDetallesCasoUso;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;

public class ListarHistoriaDetallesCasoUsoImpl implements ListarHistoriaDetallesCasoUso {

    private final HistoriaDetalleRepositorio repo;

    public ListarHistoriaDetallesCasoUsoImpl(HistoriaDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<HistoriaDetalle> ejecutar() {
        return repo.listar();
    }
}