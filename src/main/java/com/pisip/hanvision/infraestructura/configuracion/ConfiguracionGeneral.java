package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.EstudiosProfesionalesRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.HistoriaDetalleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.HistoriaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.MenuRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.PersonaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.RolMenuRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.RolRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.TipoDetalleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.TipoHistoriaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.UserRoleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.UsuarioRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.EstudiosProfesionalesJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaDetalleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.MenuJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.PersonaJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.RolMenuJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.RoleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.TipoDetalleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.TipoHistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UserRoleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UsuarioJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.EstudiosProfesionalesSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaDetalleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.MenuSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.PersonaSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.RolMenuSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.RoleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.TipoDetalleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.TipoHistoriaSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.UserRoleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.UsuarioSpringDataJpaRepository;

@Configuration
public class ConfiguracionGeneral {

    // @Bean
    // public UsuarioRepositorio usuarioRepositorio(
    //         UsuarioSpringDataJpaRepository repo,
    //         UsuarioJpaMapper mapper) {
    //     return new UsuarioRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public RoleRepositorio roleRepositorio(
    //         RoleSpringDataJpaRepository repo,
    //         RoleJpaMapper mapper) {
    //     return new RolRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public UserRoleRepositorio userRoleRepositorio(
    //         UserRoleSpringDataJpaRepository repo,
    //         UserRoleJpaMapper mapper) {
    //     return new UserRoleRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public HistoriaRepositorio historiaRepositorio(
    //         HistoriaSpringDataJpaRepository repo,
    //         HistoriaJpaMapper mapper) {
    //     return new HistoriaRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public HistoriaDetalleRepositorio historiaDetalleRepositorio(
    //         HistoriaDetalleSpringDataJpaRepository repo,
    //         HistoriaDetalleJpaMapper mapper) {
    //     return new HistoriaDetalleRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public TipoHistoriaRepositorio tipoHistoriaRepositorio(
    //         TipoHistoriaSpringDataJpaRepository repo,
    //         TipoHistoriaJpaMapper mapper) {
    //     return new TipoHistoriaRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public TipoDetalleRepositorio tipoDetalleRepositorio(
    //         TipoDetalleSpringDataJpaRepository repo,
    //         TipoDetalleJpaMapper mapper) {
    //     return new TipoDetalleRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public EstudiosProfesionalesRepositorio estudiosProfesionalesRepositorio(
    //         EstudiosProfesionalesSpringDataJpaRepository repo,
    //         EstudiosProfesionalesJpaMapper mapper) {
    //     return new EstudiosProfesionalesRepositorioAdaptador(repo, mapper);
    // }

    // // =========================
    // // MENU
    // // =========================
    // @Bean
    // public MenuRepositorio menuRepositorio(
    //         MenuSpringDataJpaRepository repo,
    //         MenuJpaMapper mapper) {
    //     return new MenuRepositorioAdaptador(repo, mapper);
    // }

    // // =========================
    // // ROL MENU
    // // =========================
    // @Bean
    // public RolMenuRepositorio rolMenuRepositorio(
    //         RolMenuSpringDataJpaRepository repo,
    //         RolMenuJpaMapper mapper) {
    //     return new RolMenuRepositorioAdaptador(repo, mapper);
    // }

    // @Bean
    // public PersonaRepositorio rolMenuRepositorio(
    //         PersonaSpringDataJpaRepository repo,
    //         PersonaJpaMapper mapper) {
    //     return new PersonaRepositorioAdaptador(repo, mapper);
    // }
}
