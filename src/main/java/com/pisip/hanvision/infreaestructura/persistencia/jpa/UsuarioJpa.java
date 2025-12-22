package com.pisip.hanvision.infreaestructura.persistencia.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usuario")
public class UsuarioJpa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Long idUsuario;

	@Column(name = "username", nullable = false, unique = true, length = 80)
	private String username;

	@Column(name = "password_hash", nullable = false)
	private String passwordHash;

	@Column(name = "rol", nullable = false, length = 40)
	private String rol;

	@Column(name = "activo", nullable = false)
	private Boolean activo = true;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_profesional")
	private EstudiosProfesionalesJpa estudiosProfesional;

}
