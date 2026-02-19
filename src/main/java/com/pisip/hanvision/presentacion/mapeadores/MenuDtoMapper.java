package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.presentacion.dto.request.MenuRequestDto;
import com.pisip.hanvision.presentacion.dto.response.MenuResponseDto;

@Mapper(componentModel = "spring")
public interface MenuDtoMapper {

    @Mapping(target = "parentId.id", source = "parentId")
    Menu aDominio(MenuRequestDto dto);

    // ------------------------------
    // Mapear Dominio a DTO de respuesta
    // ------------------------------
    @Mapping(target = "parentId", source = "parentId", qualifiedByName = "domainToDtoParent")
    MenuResponseDto aDto(Menu menu);

    @Named("domainToDtoParent")
    default MenuResponseDto mapParent(Menu parent) {
        if (parent == null) {
            return null;
        }
        MenuResponseDto dto = new MenuResponseDto();
        dto.setId(parent.getId());
        dto.setTitulo(parent.getTitulo());
        dto.setCodigo(parent.getCodigo());
        // Opcional: puedes mapear más campos si quieres
        return dto;
    }
}