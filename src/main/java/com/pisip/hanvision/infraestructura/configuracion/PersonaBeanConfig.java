package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.BuscarPersonaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.persona.CrearPersonaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.persona.EliminarPersonaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.persona.ListarPersonasCasoUso;
import com.pisip.hanvision.aplicacion.casouso.impl.persona.BuscarPersonaPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.persona.CrearPersonaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.persona.EliminarPersonaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.persona.ListarPersonasCasoUsoImpl;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;

@Configuration
public class PersonaBeanConfig {

    @Bean
    public CrearPersonaCasoUso crearPersonaCasoUso(PersonaRepositorio personaRepositorio) {
        return new CrearPersonaCasoUsoImpl(personaRepositorio);
    }

    @Bean
    public ListarPersonasCasoUso listarPersonasCasoUso(PersonaRepositorio personaRepositorio) {
        return new ListarPersonasCasoUsoImpl(personaRepositorio);
    }

    @Bean
    public BuscarPersonaPorIdCasoUso buscarPersonaPorIdCasoUso(PersonaRepositorio personaRepositorio) {
        return new BuscarPersonaPorIdCasoUsoImpl(personaRepositorio);
    }

    @Bean
    public EliminarPersonaCasoUso eliminarPersonaCasoUso(PersonaRepositorio personaRepositorio) {
        return new EliminarPersonaCasoUsoImpl(personaRepositorio);
    }
}
