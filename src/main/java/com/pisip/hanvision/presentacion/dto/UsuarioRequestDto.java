package com.pisip.hanvision.presentacion.dto;

import java.util.Set;

public class UsuarioRequestDto {
	public String username;
	public String password; // entra en plano, luego lo hasheas
	public Set<String> rol;
	public Boolean activo;
	public Long idEstudio; // si lo estás relacionando a estudios
}