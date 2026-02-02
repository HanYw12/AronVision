package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.UserRoleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.UserRoleResponseDto;

@Mapper(componentModel = "spring")
public interface UserRoleDtoMapper {

    @Mapping(target = "usuario", expression = "java(usuarioDesdeId(dto.getUsuarioId()))")
    @Mapping(target = "role", expression = "java(roleDesdeId(dto.getRoleId()))")
    UserRole aDominio(UserRoleRequestDto dto);

    // @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "role.id", target = "roleId")
    UserRoleResponseDto aDto(UserRole ur);

    // Helpers
    default Usuario usuarioDesdeId(Long id) {
        if (id == null)
            return null;
        Usuario u = new Usuario();
        u.setIdUsuario(id);
        return u;
    }

    default Role roleDesdeId(Long id) {
        if (id == null)
            return null;
        Role r = new Role();
        r.setId(id);
        return r;
    }
}