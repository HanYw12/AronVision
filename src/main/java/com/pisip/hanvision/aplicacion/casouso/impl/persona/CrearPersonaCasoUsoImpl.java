package com.pisip.hanvision.aplicacion.casouso.impl.persona;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.CrearPersonaCasoUso;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;

public class CrearPersonaCasoUsoImpl implements CrearPersonaCasoUso {

    private final PersonaRepositorio repo;

    public CrearPersonaCasoUsoImpl(PersonaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Persona ejecutar(Persona persona) {
        if (!repo.buscarPorCedula(persona.getCedula()).isEmpty()) {
            return null;
        }
        return repo.guardar(persona);
    }
}
