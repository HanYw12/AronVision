package com.pisip.hanvision.aplicacion.casouso.impl.estudio;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.ListarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;

public class ListarEstudiosProfesionalesCasoUsoImpl implements ListarEstudiosProfesionalesCasoUso {

    private final EstudiosProfesionalesRepositorio repo;

    public ListarEstudiosProfesionalesCasoUsoImpl(EstudiosProfesionalesRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<EstudiosProfesionales> ejecutar() {
        return repo.listar();
    }
}
