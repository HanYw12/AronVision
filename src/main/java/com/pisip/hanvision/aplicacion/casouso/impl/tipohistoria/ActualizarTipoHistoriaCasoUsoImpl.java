package com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria;

import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.ActualizarTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;

public class ActualizarTipoHistoriaCasoUsoImpl implements ActualizarTipoHistoriaCasoUso {

    private final TipoHistoriaRepositorio repo;

    public ActualizarTipoHistoriaCasoUsoImpl(TipoHistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public TipoHistoria ejecutar(Long id, TipoHistoria cambios) {
        TipoHistoria existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("TipoHistoria no encontrado con id: " + id));

        existente.setCodigo(cambios.getCodigo());
        existente.setDescripcion(cambios.getDescripcion());
        existente.setNombre(cambios.getNombre());
        existente.setActivo(cambios.getActivo());

        return repo.guardar(existente);
    }
}