package com.pisip.hanvision.aplicacion.casouso.entrada.persona;

import java.util.List;

import com.pisip.hanvision.dominio.entidades.Persona;

public interface BuscarPersonaPorNombreCasoUso {
    List<Persona> ejecutar(String nombre);
}
