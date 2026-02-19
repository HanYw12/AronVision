package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.CambioContrasenia;
import com.pisip.hanvision.presentacion.dto.request.CambiarPasswordDtoRequest;

@Mapper(componentModel = "spring")
public interface CambioContraseniaDtoMapper {
    CambioContrasenia aDominio(CambiarPasswordDtoRequest dto);
}
