package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.HistoriaDetalleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.HistoriaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaDetalleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaDetalleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaSpringDataJpaRepository;

@Configuration
public class HistoriaConfig {

    @Bean
    public HistoriaRepositorio historiaRepositorio(
            HistoriaSpringDataJpaRepository repo,
            HistoriaJpaMapper mapper) {
        return new HistoriaRepositorioAdaptador(repo, mapper);
    }

    @Bean
    public HistoriaDetalleRepositorio historiaDetalleRepositorio(
            HistoriaDetalleSpringDataJpaRepository repo,
            HistoriaDetalleJpaMapper mapper) {
        return new HistoriaDetalleRepositorioAdaptador(repo, mapper);
    }
}
