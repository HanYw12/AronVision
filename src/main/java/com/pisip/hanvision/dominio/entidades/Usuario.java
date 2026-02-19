package com.pisip.hanvision.dominio.entidades;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Usuario {

	private Long idUsuario;
	private String username;
	private String email;
	private Boolean firstLogin;
	private String passwordHash;
	private Set<UserRole> rol;
	private Boolean activo;
	private List<EstudiosProfesionales> estudiosProfesional;
	private Persona persona;
	private List<Historia> historiasAtendidas = new ArrayList<>();

	public Persona getPersona() {
		return persona;
	}

	public Boolean getFirstLogin() {
		return firstLogin;
	}

	public void setFirstLogin(Boolean firstLogin) {
		this.firstLogin = firstLogin;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

	public List<Historia> getHistoriasAtendidas() {
		return historiasAtendidas;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setHistoriasAtendidas(List<Historia> historiasAtendidas) {
		this.historiasAtendidas = historiasAtendidas;
	}

	public Usuario() {
	}

	@Override
	public String toString() {
		return "Usuario [idUsuario=" + idUsuario + ", username=" + username + ", passwordHash=" + passwordHash
				+ ", rol=" + rol + ", activo=" + activo + ", estudiosProfesional=" + estudiosProfesional + ", persona="
				+ persona + ", historiasAtendidas=" + historiasAtendidas + "]";
	}

	public Usuario(Long idUsuario, String username, String passwordHash, Set<UserRole> rol, Boolean activo,
			List<EstudiosProfesionales> estudiosProfesional, Persona persona, List<Historia> historiasAtendidas) {
		this.idUsuario = idUsuario;
		this.username = username;
		this.passwordHash = passwordHash;
		this.rol = rol;
		this.activo = activo;
		this.estudiosProfesional = estudiosProfesional;
		this.persona = persona;
		this.historiasAtendidas = historiasAtendidas;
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

	public Set<UserRole> getRol() {
		return rol;
	}

	public void setRol(Set<UserRole> rol) {
		this.rol = rol;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	public List<EstudiosProfesionales> getEstudiosProfesional() {
		return estudiosProfesional;
	}

	public void setEstudiosProfesional(List<EstudiosProfesionales> estudiosProfesional) {
		this.estudiosProfesional = estudiosProfesional;
	}
}