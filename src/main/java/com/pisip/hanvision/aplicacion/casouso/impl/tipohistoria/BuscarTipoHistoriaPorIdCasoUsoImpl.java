package com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.BuscarTipoHistoriaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;

public class BuscarTipoHistoriaPorIdCasoUsoImpl implements BuscarTipoHistoriaPorIdCasoUso {

    private final TipoHistoriaRepositorio repo;

    public BuscarTipoHistoriaPorIdCasoUsoImpl(TipoHistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public TipoHistoria ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("TipoHistoria no encontrado con id: " + id));
    }
}
