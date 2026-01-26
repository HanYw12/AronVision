package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "estudios_profesionales")
public class EstudiosProfesionalesJpa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_estudio")
	private Long idEstudio;

	@Column(name = "profecional", nullable = false, length = 200)
	private String profesional;

	@Column(name = "titulo", nullable = false, length = 200)
	private String titulo;

	@Column(name = "institucion", nullable = false, length = 200)
	private String institucion;

	@Column(name = "nivel", length = 100)
	private String nivel; // Ej: Técnico, Licenciatura, Especialidad, Maestría, Doctorado

	@Column(name = "fecha_inicio")
	private LocalDate fechaInicio;

	@Column(name = "fecha_fin")
	private LocalDate fechaFin;

	@Column(name = "en_curso", nullable = false)
	private Boolean enCurso = false;

	@Column(name = "observaciones")
	private String observaciones;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_usuario", nullable = false)
	private UsuarioJpa usuario;

}