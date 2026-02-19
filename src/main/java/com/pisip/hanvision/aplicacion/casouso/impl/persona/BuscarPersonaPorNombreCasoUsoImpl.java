package com.pisip.hanvision.aplicacion.casouso.impl.persona;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.BuscarPersonaPorNombreCasoUso;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;

public class BuscarPersonaPorNombreCasoUsoImpl implements BuscarPersonaPorNombreCasoUso {

    private final PersonaRepositorio repo;

    public BuscarPersonaPorNombreCasoUsoImpl(PersonaRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<Persona> ejecutar(String nombre) {
        return repo.buscarPorNombre(nombre);
    }
}
