package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.util.List;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
public class UsuarioJpa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario")
	private Long idUsuario;

	@Column(name = "username", nullable = false, unique = true, length = 80)
	private String username;

	@Column(name = "email", nullable = false, length = 80)
	private String email;

	@Column(name = "password_hash", nullable = false)
	private String passwordHash;

	@Column(name = "first_login")
	private Boolean firstLogin;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<UserRoleJpa> userRoles;

	@Column(name = "activo", nullable = false)
	private Boolean activo;

	@OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<EstudiosProfesionalesJpa> estudiosProfesionales;
}
