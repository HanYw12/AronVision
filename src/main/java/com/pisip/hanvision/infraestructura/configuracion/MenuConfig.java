package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.MenuRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.RolMenuRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.MenuJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.RolMenuJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.MenuSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.RolMenuSpringDataJpaRepository;

@Configuration
public class MenuConfig {

    @Bean
    public MenuRepositorio menuRepositorio(
            MenuSpringDataJpaRepository repo,
            MenuJpaMapper mapper) {
        return new MenuRepositorioAdaptador(repo, mapper);
    }

    @Bean
    public RolMenuRepositorio rolMenuRepositorio(
            RolMenuSpringDataJpaRepository repo,
            RolMenuJpaMapper mapper) {
        return new RolMenuRepositorioAdaptador(repo, mapper);
    }
}
