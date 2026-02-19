package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoDetalleJpa;

@Mapper(componentModel = "spring")
public interface TipoDetalleJpaMapper {

    TipoDetalle toDomain(TipoDetalleJpa entity);

    @Mapping(target = "tipoHistoria", ignore = true) // 🔥 CORTE DEL LOOP
    @Mapping(target = "historiaDetalles", ignore = true)
    TipoDetalleJpa toEntityJpa(TipoDetalle domain);
}