package com.pisip.hanvision.aplicacion.casouso.impl.estudio;

import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.EliminarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;

public class EliminarEstudiosProfesionalesCasoUsoImpl implements EliminarEstudiosProfesionalesCasoUso {

    private final EstudiosProfesionalesRepositorio repo;

    public EliminarEstudiosProfesionalesCasoUsoImpl(EstudiosProfesionalesRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Estudio profesional no encontrado con id: " + id));
        // repo.eliminarPorId(id); cambiar
    }
}
