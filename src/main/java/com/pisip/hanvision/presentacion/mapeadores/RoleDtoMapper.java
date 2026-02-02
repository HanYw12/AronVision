package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.presentacion.dto.request.RoleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.RoleResponseDto;

@Mapper(componentModel = "spring")
public interface RoleDtoMapper {

    Role aDominio(RoleRequestDto dto);

    RoleResponseDto aDto(Role role);
}