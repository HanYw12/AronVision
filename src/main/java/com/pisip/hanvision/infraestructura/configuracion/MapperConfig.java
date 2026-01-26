package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.aplicacion.casouso.entrada.RolRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UsuarioJpaMapper;

@Configuration
public class MapperConfig {

    // @Bean
    // public UsuarioJpaMapper usuarioJpaMapper(RolRepositorio rolRepositorio) {
    //     return new UsuarioJpaMapper(rolRepositorio);
    // }

}
