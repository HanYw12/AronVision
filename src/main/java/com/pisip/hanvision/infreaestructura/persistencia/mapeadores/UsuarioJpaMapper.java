package com.pisip.hanvision.infreaestructura.persistencia.mapeadores;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infreaestructura.persistencia.jpa.EstudiosProfesionalesJpa;
import com.pisip.hanvision.infreaestructura.persistencia.jpa.UsuarioJpa;

public class UsuarioJpaMapper {

	public Usuario aDominio(UsuarioJpa jpa) {
		if (jpa == null)
			return null;

		return new Usuario(jpa.getIdUsuario(), jpa.getUsername(), jpa.getPasswordHash(), jpa.getRol(), jpa.getActivo(),
				aDominio(jpa.getEstudiosProfesional()));
	}

	public UsuarioJpa aJpa(Usuario dominio) {
		if (dominio == null)
			return null;

		UsuarioJpa jpa = new UsuarioJpa();
		jpa.setIdUsuario(dominio.getIdUsuario());
		jpa.setUsername(dominio.getUsername());
		jpa.setPasswordHash(dominio.getPasswordHash());
		jpa.setRol(dominio.getRol());
		jpa.setActivo(dominio.getActivo());
		jpa.setEstudiosProfesional(aJpa(dominio.getEstudiosProfesional()));
		return jpa;
	}

	private EstudiosProfesionales aDominio(EstudiosProfesionalesJpa jpa) {
		if (jpa == null)
			return null;
		return new EstudiosProfesionales(jpa.getIdEstudio(), jpa.getTitulo(), jpa.getInstitucion(), jpa.getNivel(),
				jpa.getFechaInicio(), jpa.getFechaFin(), jpa.getEnCurso(), jpa.getObservaciones());
	}

	private EstudiosProfesionalesJpa aJpa(EstudiosProfesionales dominio) {
		if (dominio == null)
			return null;
		EstudiosProfesionalesJpa jpa = new EstudiosProfesionalesJpa();
		jpa.setIdEstudio(dominio.getIdEstudio());
		jpa.setTitulo(dominio.getTitulo());
		jpa.setInstitucion(dominio.getInstitucion());
		jpa.setNivel(dominio.getNivel());
		jpa.setFechaInicio(dominio.getFechaInicio());
		jpa.setFechaFin(dominio.getFechaFin());
		jpa.setEnCurso(dominio.getEnCurso() != null ? dominio.getEnCurso() : false);
		jpa.setObservaciones(dominio.getObservaciones());
		return jpa;
	}
}