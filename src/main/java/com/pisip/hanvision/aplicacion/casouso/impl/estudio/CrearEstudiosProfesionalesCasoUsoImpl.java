package com.pisip.hanvision.aplicacion.casouso.impl.estudio;

import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.CrearEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;

public class CrearEstudiosProfesionalesCasoUsoImpl implements CrearEstudiosProfesionalesCasoUso {

    private final EstudiosProfesionalesRepositorio repo;

    public CrearEstudiosProfesionalesCasoUsoImpl(EstudiosProfesionalesRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public EstudiosProfesionales ejecutar(EstudiosProfesionales e) {
        return repo.guardar(e);
    }
}
