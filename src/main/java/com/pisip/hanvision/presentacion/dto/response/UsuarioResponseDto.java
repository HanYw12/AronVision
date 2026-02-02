package com.pisip.hanvision.presentacion.dto.response;

import java.util.Set;

public class UsuarioResponseDto {
	public Long idUsuario;
	public String username;
	public Set<Long> rol;
	public Boolean activo;
	public Long idEstudio;
}