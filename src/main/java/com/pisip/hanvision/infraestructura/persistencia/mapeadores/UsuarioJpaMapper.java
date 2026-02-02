package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.jpa.EstudiosProfesionalesJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UserRoleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface UsuarioJpaMapper {

	// ============================
	// JPA -> DOMINIO
	// ============================

	@Mapping(target = "rol", source = "userRoles", qualifiedByName = "userRolesToIds")
	@Mapping(target = "estudiosProfesional", source = "estudiosProfesionales", qualifiedByName = "estudiosToIds")
	Usuario toDomain(UsuarioJpa entity);

	// ============================
	// DOMINIO -> JPA
	// ============================

	@Mapping(target = "userRoles", source = "rol", qualifiedByName = "idsToUserRoles")
	@Mapping(target = "estudiosProfesionales", source = "estudiosProfesional", qualifiedByName = "idsToEstudios")
	UsuarioJpa toEntityJpa(Usuario domain);

	// ============================
	// HELPERS
	// ============================

	// UserRoleJpa -> role_id
	@Named("userRolesToIds")
	default Set<Long> userRolesToIds(List<UserRoleJpa> userRoles) {
		if (userRoles == null)
			return Set.of();

		return userRoles.stream()
				.filter(ur -> ur.getRole() != null)
				.map(ur -> ur.getRole().getId())
				.collect(Collectors.toSet());
	}

	// role_id -> UserRoleJpa
	@Named("idsToUserRoles")
	default List<UserRoleJpa> idsToUserRoles(Set<Long> roleIds) {
		if (roleIds == null)
			return List.of();

		return roleIds.stream().map(roleId -> {
			RoleJpa role = new RoleJpa();
			role.setId(roleId); // 👈 SOLO referencia

			UserRoleJpa ur = new UserRoleJpa();
			ur.setRole(role);
			ur.setActivo(true);

			return ur;
		}).collect(Collectors.toList());
	}

	// EstudiosProfesionalesJpa -> id
	@Named("estudiosToIds")
	default List<Long> estudiosToIds(Set<EstudiosProfesionalesJpa> estudios) {
		if (estudios == null)
			return List.of();

		return estudios.stream()
				.map(EstudiosProfesionalesJpa::getIdEstudio)
				.collect(Collectors.toList());
	}

	// id -> EstudiosProfesionalesJpa
	@Named("idsToEstudios")
	default Set<EstudiosProfesionalesJpa> idsToEstudios(List<Long> ids) {
		if (ids == null)
			return Set.of();

		return ids.stream().map(id -> {
			EstudiosProfesionalesJpa e = new EstudiosProfesionalesJpa();
			e.setIdEstudio(id); // 👈 SOLO referencia
			return e;
		}).collect(Collectors.toSet());
	}
}