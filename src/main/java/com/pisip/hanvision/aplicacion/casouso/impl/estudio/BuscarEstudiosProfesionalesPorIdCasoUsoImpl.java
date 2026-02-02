package com.pisip.hanvision.aplicacion.casouso.impl.estudio;

import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.BuscarEstudiosProfesionalesPorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;

public class BuscarEstudiosProfesionalesPorIdCasoUsoImpl implements BuscarEstudiosProfesionalesPorIdCasoUso {

    private final EstudiosProfesionalesRepositorio repo;

    public BuscarEstudiosProfesionalesPorIdCasoUsoImpl(EstudiosProfesionalesRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public EstudiosProfesionales ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Estudio profesional no encontrado con id: " + id));
    }
}
