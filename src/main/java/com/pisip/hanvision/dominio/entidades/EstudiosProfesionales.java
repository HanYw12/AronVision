package com.pisip.hanvision.dominio.entidades;

import java.time.LocalDate;

public class EstudiosProfesionales {

	private Long idEstudio;
	private String profesional;
	private String titulo;
	private String institucion;
	private String nivel;
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	private Boolean enCurso;
	private String observaciones;
	private Usuario usuario;

	@Override
	public String toString() {
		return "EstudiosProfesionales [idEstudio=" + idEstudio + ", profesional=" + profesional + ", titulo=" + titulo
				+ ", institucion=" + institucion + ", nivel=" + nivel + ", fechaInicio=" + fechaInicio + ", fechaFin="
				+ fechaFin + ", enCurso=" + enCurso + ", observaciones=" + observaciones + "]";
	}

	public EstudiosProfesionales() {
	}

	public EstudiosProfesionales(Long idEstudio, String titulo, String institucion, String nivel, LocalDate fechaInicio,
			LocalDate fechaFin, Boolean enCurso, String observaciones, Usuario usuario) {
		this.idEstudio = idEstudio;
		this.titulo = titulo;
		this.institucion = institucion;
		this.nivel = nivel;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.enCurso = enCurso;
		this.observaciones = observaciones;
		this.usuario = usuario;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public Long getIdEstudio() {
		return idEstudio;
	}

	public void setIdEstudio(Long idEstudio) {
		this.idEstudio = idEstudio;
	}

	public String getProfesional() {
		return profesional;
	}

	public void setProfesional(String profesional) {
		this.profesional = profesional;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getInstitucion() {
		return institucion;
	}

	public void setInstitucion(String institucion) {
		this.institucion = institucion;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getNivel() {
		return nivel;
	}

	public void setNivel(String nivel) {
		this.nivel = nivel;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Boolean getEnCurso() {
		return enCurso;
	}

	public void setEnCurso(Boolean enCurso) {
		this.enCurso = enCurso;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

}