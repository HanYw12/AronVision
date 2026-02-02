package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.EstudiosProfesionalesRequestDto;
import com.pisip.hanvision.presentacion.dto.response.EstudiosProfesionalesResponseDto;

@Mapper(componentModel = "spring")
public interface EstudiosProfesionalesDtoMapper {

    // REQUEST → DOMINIO
    @Mapping(target = "idEstudio", ignore = true)
    @Mapping(target = "usuario", expression = "java(usuarioDesdeId(dto.getUsuario()))")
    EstudiosProfesionales aDominio(EstudiosProfesionalesRequestDto dto);

    // DOMINIO → RESPONSE (si tu response tiene usuario como Long)
    @Mapping(source = "usuario.idUsuario", target = "usuarioId")
    EstudiosProfesionalesResponseDto aDto(EstudiosProfesionales ep);

    // Helper
    default Usuario usuarioDesdeId(Long id) {
        if (id == null)
            return null;
        Usuario u = new Usuario();
        u.setIdUsuario(id);
        return u;
    }
}