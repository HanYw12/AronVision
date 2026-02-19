package com.pisip.hanvision.presentacion.mapeadores;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.UserRoleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.UserRoleResponseDto;

@Mapper(componentModel = "spring")
public interface UserRoleDtoMapper {

    default List<UserRole> aDominio(UserRoleRequestDto dto) {
        if (dto == null || dto.getUsuarioId() == null || dto.getRoleId() == null) {
            return Collections.emptyList();
        }

        List<UserRole> userRoles = new ArrayList<>();
        Usuario usuario = createUsuario(dto.getUsuarioId());
        Boolean activo = dto.getActivo() != null ? dto.getActivo() : true;

        for (Long roleId : dto.getRoleId()) {
            UserRole userRole = new UserRole();
            userRole.setUsuario(usuario);
            userRole.setRole(createRole(roleId));
            userRole.setActivo(activo);
            userRoles.add(userRole);
        }

        return userRoles;
    }

    default UserRoleResponseDto aDto(List<UserRole> ur) {
        UserRoleResponseDto dto = new UserRoleResponseDto();
        if (ur.size() != 0) {
            return null;
        }
        dto.setUsuarioId(ur.get(0).getUsuario().getIdUsuario());
        List<Long> roles = new ArrayList<>();
        for (UserRole userRole : ur) {
            roles.add(userRole.getRole().getId());
        }
        dto.setRoleId(roles);

        return dto;

    }

    // @Mapping(target = "activo", source = "activo")
    // @Mapping(target = "usuario", source = "usuarioId", qualifiedByName =
    // "createUsuario")
    // @Mapping(target = "role", source = "roleId", qualifiedByName = "createRole")
    // List<UserRole> aDominio(UserRoleRequestDto dto);

    // // Métodos auxiliares
    // @Named("createUsuario")
    default Usuario createUsuario(Long id) {
        if (id == null)
            return null;
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        return usuario;
    }

    // @Named("createRole")
    default Role createRole(Long id) {
        if (id == null)
            return null;
        Role role = new Role();
        role.setId(id);
        return role;
    }

    // @Mapping(source = "usuario.id", target = "usuarioId")

    // Helpers
    default Usuario usuarioDesdeId(Long id) {
        if (id == null)
            return null;
        Usuario u = new Usuario();
        u.setIdUsuario(id);
        return u;
    }

    @Named("idToRole")
    default Set<Role> idToUserRole(Set<Long> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            return null;
        }
        return roleIds.stream()
                .map(id -> {
                    Role role = new Role();
                    role.setId(id);
                    return role;
                })
                .collect(Collectors.toSet());
    }

}