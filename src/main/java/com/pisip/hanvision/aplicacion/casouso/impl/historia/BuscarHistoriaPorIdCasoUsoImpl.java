package com.pisip.hanvision.aplicacion.casouso.impl.historia;

import com.pisip.hanvision.aplicacion.casouso.entrada.historia.BuscarHistoriaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;

public class BuscarHistoriaPorIdCasoUsoImpl implements BuscarHistoriaPorIdCasoUso {

    private final HistoriaRepositorio repo;

    public BuscarHistoriaPorIdCasoUsoImpl(HistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Historia ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Historia no encontrada con id: " + id));
    }
}
