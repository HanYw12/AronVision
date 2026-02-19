package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.presentacion.dto.request.RolMenuRequestDto;
import com.pisip.hanvision.presentacion.dto.response.RolMenuResponseDto;

@Mapper(componentModel = "spring", uses = { RoleDtoMapper.class, MenuDtoMapper.class })
public interface RolMenuDtoMapper {

    // Dominio -> Response (usa RoleDtoMapper y MenuDtoMapper automáticamente)
    RolMenuResponseDto aDto(RolMenu rm);

    // Request -> Dominio (Long -> objetos Role/Menu)
    @Mapping(target = "id", ignore = true) // opcional, recomendado si es "crear"
    @Mapping(target = "rolId", expression = "java(roleDesdeId(dto.getRolId()))")
    @Mapping(target = "menuId", expression = "java(menuDesdeId(dto.getMenuId()))")
    RolMenu aDominio(RolMenuRequestDto dto);

    // =========================
    // Helpers
    // =========================
    default Role roleDesdeId(Long id) {
        if (id == null)
            return null;
        Role r = new Role();
        r.setId(id);
        return r;
    }

    default Menu menuDesdeId(Long id) {
        if (id == null)
            return null;
        Menu m = new Menu();
        m.setId(id);
        return m;
    }
}