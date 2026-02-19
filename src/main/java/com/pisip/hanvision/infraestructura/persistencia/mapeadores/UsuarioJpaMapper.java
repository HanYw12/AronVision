package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.jpa.EstudiosProfesionalesJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UserRoleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring", uses = { UserRoleJpaMapper.class, EstudiosProfesionalesJpaMapper.class })
public interface UsuarioJpaMapper {

	// ========== MÉTODOS PRINCIPALES ==========

	/**
	 * Convierte UsuarioJpa (entidad JPA) a Usuario (dominio)
	 */
	@Mapping(target = "rol", source = "userRoles", qualifiedByName = "userRolesJpaToDomain")
	@Mapping(target = "estudiosProfesional", source = "estudiosProfesionales", ignore = true)
	Usuario toDomain(UsuarioJpa entity);

	/**
	 * Convierte Usuario (dominio) a UsuarioJpa (entidad JPA)
	 */
	@Mapping(target = "userRoles", source = "rol", ignore = true)
	@Mapping(target = "estudiosProfesionales", source = "estudiosProfesional", qualifiedByName = "estudiosToJpa")
	@Mapping(target = "passwordHash", source = "passwordHash")
	UsuarioJpa toEntityJpa(Usuario domain);

	// ========== MÉTODOS DE CONVERSIÓN PARA ROLES ==========

	/**
	 * Convierte List<UserRoleJpa> a Set<UserRole>
	 */
	@Named("userRolesJpaToDomain")
	default Set<UserRole> userRolesJpaToDomain(List<UserRoleJpa> userRolesJpa) {
		if (userRolesJpa == null || userRolesJpa.isEmpty()) {
			return null;
		}
		return userRolesJpa.stream()
				.map(userRoleJpa -> {
					UserRole role = new UserRole();
					role.setId(userRoleJpa.getId());
					role.setActivo(userRoleJpa.getActivo());

					// Crear y configurar Role
					Role domainRole = new Role();
					domainRole.setId(userRoleJpa.getRole().getId());
					domainRole.setNombre(userRoleJpa.getRole().getNombre());
					// Agregar más campos si existen
					role.setRole(domainRole);

					// Crear y configurar Usuario
					Usuario usuario = new Usuario();
					usuario.setIdUsuario(userRoleJpa.getUser().getIdUsuario());
					usuario.setUsername(userRoleJpa.getUser().getUsername());
					// Agregar más campos si existen
					role.setUsuario(usuario);

					return role;
				})
				.collect(Collectors.toSet());
	}

	/**
	 * Convierte Set<UserRole> a List<UserRoleJpa>
	 */
	@Named("userRolesToJpa")
	default List<UserRoleJpa> userRolesToJpa(Set<UserRole> roles) {
		if (roles == null || roles.isEmpty()) {
			return null;
		}
		return roles.stream()
				.map(role -> {
					UserRoleJpa userRoleJpa = new UserRoleJpa();
					userRoleJpa.setId(role.getId());

					// Si necesitas mapear la relación con RoleJpa
					// RoleJpa roleJpa = new RoleJpa();
					// roleJpa.setId(role.getId());
					// roleJpa.setNombre(role.getNombre());
					// userRoleJpa.setRole(roleJpa);

					// Si necesitas mapear la relación con Usuario
					// Esto se manejaría en el servicio al guardar

					return userRoleJpa;
				})
				.collect(Collectors.toList());
	}

	// ========== MÉTODOS DE CONVERSIÓN PARA ESTUDIOS ==========

	/**
	 * Convierte Set<EstudiosProfesionalesJpa> a List<EstudiosProfesionales>
	 */
	@Named("estudiosJpaToDomain")
	default List<EstudiosProfesionales> estudiosJpaToDomain(Set<EstudiosProfesionalesJpa> estudiosJpa) {
		if (estudiosJpa == null || estudiosJpa.isEmpty()) {
			return null;
		}
		return estudiosJpa.stream()
				.map(estudioJpa -> {
					EstudiosProfesionales estudio = new EstudiosProfesionales();
					estudio.setIdEstudio(estudioJpa.getIdEstudio());
					// Mapear otros campos si existen
					return estudio;
				})
				.collect(Collectors.toList());
	}

	/**
	 * Convierte List<EstudiosProfesionales> a Set<EstudiosProfesionalesJpa>
	 */
	@Named("estudiosToJpa")
	default Set<EstudiosProfesionalesJpa> estudiosToJpa(List<EstudiosProfesionales> estudios) {
		if (estudios == null || estudios.isEmpty()) {
			return null;
		}
		return estudios.stream()
				.map(estudio -> {
					EstudiosProfesionalesJpa estudioJpa = new EstudiosProfesionalesJpa();
					estudioJpa.setIdEstudio(estudio.getIdEstudio());
					// Mapear otros campos si existen
					return estudioJpa;
				})
				.collect(Collectors.toSet());
	}

	// ========== MÉTODOS PARA ACTUALIZACIÓN ==========

	/**
	 * Actualiza una entidad JPA existente desde el dominio
	 */
	@Mapping(target = "idUsuario", ignore = true)
	@Mapping(target = "userRoles", source = "rol", qualifiedByName = "userRolesToJpa")
	@Mapping(target = "estudiosProfesionales", source = "estudiosProfesional", qualifiedByName = "estudiosToJpa")
	void updateJpaFromDomain(Usuario domain, @MappingTarget UsuarioJpa entityJpa);
}