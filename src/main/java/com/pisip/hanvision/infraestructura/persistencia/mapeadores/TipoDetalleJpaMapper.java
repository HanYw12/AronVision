package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoDetalleJpa;

@Mapper(componentModel = "spring")
public interface TipoDetalleJpaMapper {

    TipoDetalle toDomain(TipoDetalleJpa entity);

    TipoDetalleJpa toEntityJpa(TipoDetalle domain);
}