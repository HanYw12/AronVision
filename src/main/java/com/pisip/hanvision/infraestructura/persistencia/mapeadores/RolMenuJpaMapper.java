package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.infraestructura.persistencia.jpa.RolMenuJpa;

@Mapper(componentModel = "spring")
public interface RolMenuJpaMapper {

    @Mapping(source = "rol", target = "rolId")
    @Mapping(source = "menu", target = "menuId")
    RolMenu toDomain(RolMenuJpa entity);

    @Mapping(source = "rolId", target = "rol")
    @Mapping(source = "menuId", target = "menu")
    RolMenuJpa toEntityJpa(RolMenu domain);
}
