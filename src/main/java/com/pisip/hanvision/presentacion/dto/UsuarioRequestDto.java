package com.pisip.hanvision.presentacion.dto;

public class UsuarioRequestDto {
	public String username;
	public String password; // entra en plano, luego lo hasheas
	public String rol;
	public Boolean activo;
	public Long idEstudio; // si lo estás relacionando a estudios
}