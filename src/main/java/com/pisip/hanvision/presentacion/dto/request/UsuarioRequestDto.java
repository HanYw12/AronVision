package com.pisip.hanvision.presentacion.dto.request;

import java.util.List;
import java.util.Set;

import com.pisip.hanvision.dominio.entidades.Persona;

import lombok.Data;

@Data
public class UsuarioRequestDto {
	public Long idUsuario;
	public String username;
	public String email;
	public Boolean firstLogin;
	public String passwordHash; // entra en plano, luego lo hasheas
	public Set<Long> rol;
	public Boolean activo;
	public Long idEstudio; // si lo estás relacionando a estudios
	private Persona persona;
	private List<Long> historiasAtendidas;
}