package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.EstudiosProfesionalesRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.PersonaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.UsuarioRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.EstudiosProfesionalesJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.PersonaJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UsuarioJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.EstudiosProfesionalesSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.PersonaSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.UsuarioSpringDataJpaRepository;

@Configuration
public class UsuarioConfig {

    @Bean
    public UsuarioRepositorio usuarioRepositorio(
            UsuarioSpringDataJpaRepository repo,
            UsuarioJpaMapper mapper) {
        return new UsuarioRepositorioAdaptador(repo, mapper);
    }

    @Bean
    public PersonaRepositorio personaRepositorio(
            PersonaSpringDataJpaRepository repo,
            PersonaJpaMapper mapper) {
        return new PersonaRepositorioAdaptador(repo, mapper);
    }

    @Bean
    public EstudiosProfesionalesRepositorio estudiosProfesionalesRepositorio(
            EstudiosProfesionalesSpringDataJpaRepository repo,
            EstudiosProfesionalesJpaMapper mapper) {
        return new EstudiosProfesionalesRepositorioAdaptador(repo, mapper);
    }
}
