package com.pisip.hanvision.aplicacion.casouso.impl.persona;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.ListarPersonasCasoUso;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;

public class ListarPersonasCasoUsoImpl implements ListarPersonasCasoUso {

    private final PersonaRepositorio repo;

    public ListarPersonasCasoUsoImpl(PersonaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<Persona> ejecutar() {
        return repo.listar();
    }
}
