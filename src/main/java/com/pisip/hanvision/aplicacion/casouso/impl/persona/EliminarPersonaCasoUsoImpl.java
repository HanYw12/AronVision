package com.pisip.hanvision.aplicacion.casouso.impl.persona;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.EliminarPersonaCasoUso;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;

public class EliminarPersonaCasoUsoImpl implements EliminarPersonaCasoUso {

    private final PersonaRepositorio repo;

    public EliminarPersonaCasoUsoImpl(PersonaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        // repo.eliminarPorId(id);
    }
}
