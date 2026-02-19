package com.pisip.hanvision.aplicacion.casouso.impl.persona;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.BuscarPersonaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;

public class BuscarPersonaPorIdCasoUsoImpl implements BuscarPersonaPorIdCasoUso {

    private final PersonaRepositorio repo;

    public BuscarPersonaPorIdCasoUsoImpl(PersonaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Persona ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Persona no encontrada con id: " + id));
    }
}
