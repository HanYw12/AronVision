package com.uisrael.embutidos.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.embutidos.aplicacion.casosuso.entradas.IProductoInsumoCasoUso;
import com.uisrael.embutidos.aplicacion.casosuso.entradas.IProveedorCasoUso;
import com.uisrael.embutidos.aplicacion.casosuso.impl.ProductoInsumoCasoUsoImpl;
import com.uisrael.embutidos.aplicacion.casosuso.impl.ProveedorCasoUsoImpl;
import com.uisrael.embutidos.dominio.repositorios.IProductoInsumoRepositorio;
import com.uisrael.embutidos.dominio.repositorios.IProveedorRepositorio;
import com.uisrael.embutidos.infraestructura.presistencia.adaptadores.ProductoInsumoRepositorioImpl;
import com.uisrael.embutidos.infraestructura.presistencia.adaptadores.ProveedorRepositorioImpl;
import com.uisrael.embutidos.infraestructura.presistencia.mapeadores.IProductoInsumoJpaMapper;
import com.uisrael.embutidos.infraestructura.presistencia.mapeadores.IProveedorJpaMapper;
import com.uisrael.embutidos.infraestructura.respositorios.ProductoInsumoJpaRepositorio;
import com.uisrael.embutidos.infraestructura.respositorios.ProveedorJpaRepositorio;

@Configuration
public class ConfiguracionGeneral {

    @Bean
    public IProveedorCasoUso proveedorUseCase(IProveedorRepositorio repositorio) {
        return new ProveedorCasoUsoImpl(repositorio);
    }

    @Bean
    public IProductoInsumoCasoUso productoInsumoUseCase(IProductoInsumoRepositorio repositorio) {
        return new ProductoInsumoCasoUsoImpl(repositorio);
    }

    @Bean
    public IProveedorRepositorio proveedorRepositorio(
            ProveedorJpaRepositorio jpaRepositorio,
            IProveedorJpaMapper mapper) {

        return new ProveedorRepositorioImpl(jpaRepositorio, mapper);
    }

    @Bean
    public IProductoInsumoRepositorio productoInsumoRepositorio(
            ProductoInsumoJpaRepositorio jpaRepositorio,
            IProductoInsumoJpaMapper mapper) {

        return new ProductoInsumoRepositorioImpl(jpaRepositorio, mapper);
    }
}
