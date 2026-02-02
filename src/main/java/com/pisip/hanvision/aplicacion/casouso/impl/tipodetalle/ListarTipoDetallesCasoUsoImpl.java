package com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.ListarTipoDetallesCasoUso;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;

public class ListarTipoDetallesCasoUsoImpl implements ListarTipoDetallesCasoUso {

    private final TipoDetalleRepositorio repo;

    public ListarTipoDetallesCasoUsoImpl(TipoDetalleRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<TipoDetalle> ejecutar() {
        return repo.listar();
    }
}