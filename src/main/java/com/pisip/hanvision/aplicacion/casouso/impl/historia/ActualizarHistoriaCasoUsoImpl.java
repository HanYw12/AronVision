package com.pisip.hanvision.aplicacion.casouso.impl.historia;

import com.pisip.hanvision.aplicacion.casouso.entrada.historia.ActualizarHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;

public class ActualizarHistoriaCasoUsoImpl implements ActualizarHistoriaCasoUso {

    private final HistoriaRepositorio repo;

    public ActualizarHistoriaCasoUsoImpl(HistoriaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Historia ejecutar(Long id, Historia cambios) {
        Historia existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Historia no encontrada con id: " + id));

        // existente.setPaciente(cambios.getPaciente()); cambiar
        // existente.setProfesional(cambios.getProfesional());
        // existente.setTipoHistoria(cambios.getTipoHistoria());
        // existente.setEstado(cambios.getEstado());
        // existente.setObservacionGeneral(cambios.getObservacionGeneral());
        // existente.setFechaAtencion(cambios.getFechaAtencion());

        return repo.guardar(existente);
    }
}