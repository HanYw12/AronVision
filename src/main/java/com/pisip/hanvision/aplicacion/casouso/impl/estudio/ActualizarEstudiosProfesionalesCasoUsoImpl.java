package com.pisip.hanvision.aplicacion.casouso.impl.estudio;

import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.ActualizarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;

public class ActualizarEstudiosProfesionalesCasoUsoImpl implements ActualizarEstudiosProfesionalesCasoUso {

    private final EstudiosProfesionalesRepositorio repo;

    public ActualizarEstudiosProfesionalesCasoUsoImpl(EstudiosProfesionalesRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public EstudiosProfesionales ejecutar(Long id, EstudiosProfesionales cambios) {
        EstudiosProfesionales existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Estudio profesional no encontrado con id: " + id));

        // existente.setUsuario(cambios.getUsuario()); cambiar
        existente.setProfesional(cambios.getProfesional());
        existente.setTitulo(cambios.getTitulo());
        existente.setInstitucion(cambios.getInstitucion());
        existente.setNivel(cambios.getNivel());
        existente.setFechaInicio(cambios.getFechaInicio());
        existente.setFechaFin(cambios.getFechaFin());
        existente.setEnCurso(cambios.getEnCurso());
        existente.setObservaciones(cambios.getObservaciones());

        return repo.guardar(existente);
    }
}
