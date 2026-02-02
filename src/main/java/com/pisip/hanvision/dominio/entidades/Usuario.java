package com.pisip.hanvision.dominio.entidades;

import java.util.List;
import java.util.Set;

public class Usuario {

	private Long idUsuario;
	private String username;
	private String passwordHash;
	private Set<Long> rol;
	private Boolean activo;
	private List<Long> estudiosProfesional;

	@Override
	public String toString() {
		return "Usuario [idUsuario=" + idUsuario + ", username=" + username + ", passwordHash=" + passwordHash
				+ ", rol=" + rol + ", activo=" + activo + ", estudiosProfesional=" + estudiosProfesional + "]";
	}

	public Usuario() {
	}

	public Usuario(Long idUsuario, String username, String passwordHash, Set<Long> rol, Boolean activo,
			List<Long> estudiosProfesional) {
		this.idUsuario = idUsuario;
		this.username = username;
		this.passwordHash = passwordHash;
		this.rol = rol;
		this.activo = activo;
		this.estudiosProfesional = estudiosProfesional;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public Set<Long> getRol() {
		return rol;
	}

	public void setRol(Set<Long> rol) {
		this.rol = rol;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	public List<Long> getEstudiosProfesional() {
		return estudiosProfesional;
	}

	public void setEstudiosProfesional(List<Long> estudiosProfesional) {
		this.estudiosProfesional = estudiosProfesional;
	}
}