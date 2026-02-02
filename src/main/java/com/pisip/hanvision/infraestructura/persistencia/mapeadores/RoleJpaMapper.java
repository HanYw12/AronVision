package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;

@Mapper(componentModel = "spring")
public interface RoleJpaMapper {

    Role toDomain(RoleJpa entity);

    RoleJpa toEntityJpa(Role domain);
}