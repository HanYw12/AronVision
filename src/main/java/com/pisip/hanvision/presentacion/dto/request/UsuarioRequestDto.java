package com.pisip.hanvision.presentacion.dto.request;

import java.util.Set;

public class UsuarioRequestDto {
	public String username;
	public String passwordHash; // entra en plano, luego lo hasheas
	public Set<String> rol;
	public Boolean activo;
	public Long idEstudio; // si lo estás relacionando a estudios
}