package com.pisip.hanvision.presentacion.mapeadores;

import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.UsuarioRequestDto;
import com.pisip.hanvision.presentacion.dto.UsuarioResponseDto;

public class UsuarioDtoMapper {

	public Usuario aDominio(UsuarioRequestDto dto) {
		Usuario u = new Usuario();
		u.setUsername(dto.username);
		u.setPasswordHash(dto.password); // aún sin cifrar
		u.setRol(dto.rol);
		u.setActivo(dto.activo);
		return u;
	}

	public UsuarioResponseDto aDto(Usuario u) {
		UsuarioResponseDto dto = new UsuarioResponseDto();
		dto.idUsuario = u.getIdUsuario();
		dto.username = u.getUsername();
		dto.rol = u.getRol();
		dto.activo = u.getActivo();
		dto.idEstudio = (u.getEstudiosProfesional() != null) ? u.getEstudiosProfesional().getIdEstudio() : null;
		return dto;
	}
}