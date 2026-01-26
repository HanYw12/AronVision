package com.uisrael.embutidos.infraestructura.presistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;
import com.uisrael.embutidos.infraestructura.presistencia.jpa.ProductoInsumoJpa;

@Mapper(componentModel = "spring")
public interface IProductoInsumoJpaMapper {

    ProductoInsumo toDomain(ProductoInsumoJpa entity);

    ProductoInsumoJpa toEntity(ProductoInsumo productoInsumo);
}