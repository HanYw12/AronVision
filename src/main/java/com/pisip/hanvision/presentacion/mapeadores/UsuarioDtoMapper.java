package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.UsuarioRequestDto;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;

@Mapper(componentModel = "spring")
public interface UsuarioDtoMapper {

	Usuario aDominio(UsuarioRequestDto dto);

	UsuarioResponseDto aDto(Usuario u);
}