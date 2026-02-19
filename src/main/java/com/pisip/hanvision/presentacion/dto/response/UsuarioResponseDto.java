package com.pisip.hanvision.presentacion.dto.response;

import java.util.List;
import java.util.Set;

import lombok.Data;

@Data
public class UsuarioResponseDto {
	public Long idUsuario;
	public String username;
	public Boolean firstLogin;
	public String email;
	public Set<UserRoleResponseDto> rol;
	public Boolean activo;
	public List<Long> idEstudio;
	private PersonaResponseDto persona;
	private List<HistoriaResponseDto> historiasAtendidas;
}