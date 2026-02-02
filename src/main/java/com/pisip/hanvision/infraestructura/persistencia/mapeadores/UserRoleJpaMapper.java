package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UserRoleJpa;

@Mapper(componentModel = "spring")
public interface UserRoleJpaMapper {

    @Mapping(target = "usuario", source = "user")
    UserRole toDomain(UserRoleJpa entity);

    @Mapping(target = "user", source = "usuario")
    UserRoleJpa toEntityJpa(UserRole domain);
}