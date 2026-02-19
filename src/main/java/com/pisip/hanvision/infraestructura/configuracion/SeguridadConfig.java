package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.RolRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.UserRoleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.RoleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UserRoleJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.RoleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.UserRoleSpringDataJpaRepository;

@Configuration
public class SeguridadConfig {

    @Bean
    public RoleRepositorio roleRepositorio(
            RoleSpringDataJpaRepository repo,
            RoleJpaMapper mapper) {
        return new RolRepositorioAdaptador(repo, mapper);
    }

    @Bean
    public UserRoleRepositorio userRoleRepositorio(
            UserRoleSpringDataJpaRepository repo,
            UserRoleJpaMapper mapper) {
        return new UserRoleRepositorioAdaptador(repo, mapper);
    }
}
