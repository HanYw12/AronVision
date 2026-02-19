package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.HistoriaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.TipoDetalleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.TipoHistoriaRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.TipoDetalleJpaMapper;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.TipoHistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.TipoDetalleSpringDataJpaRepository;
import com.pisip.hanvision.infraestructura.repositorios.TipoHistoriaSpringDataJpaRepository;

@Configuration
public class CatalogosConfig {

    @Bean
    public TipoHistoriaRepositorio tipoHistoriaRepositorio(
            TipoHistoriaSpringDataJpaRepository repo,
            TipoHistoriaJpaMapper mapper) {
        return new TipoHistoriaRepositorioAdaptador(repo, mapper);
    }

    @Bean
    public TipoDetalleRepositorio tipoDetalleRepositorio(
            TipoDetalleSpringDataJpaRepository repo,
            TipoDetalleJpaMapper mapper) {
        return new TipoDetalleRepositorioAdaptador(repo, mapper);
    }


}
