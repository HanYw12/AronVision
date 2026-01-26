package com.pisip.hanvision.presentacion.dto;

import java.util.Set;

public class UsuarioResponseDto {
	public Long idUsuario;
	public String username;
	public Set<String> rol;
	public Boolean activo;
	public Long idEstudio;
}