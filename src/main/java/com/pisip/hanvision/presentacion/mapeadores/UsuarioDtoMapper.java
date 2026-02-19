package com.pisip.hanvision.presentacion.mapeadores;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.UsuarioRequestDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoHistoriaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UserRoleResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;

@Mapper(componentModel = "spring")
public interface UsuarioDtoMapper {

	// De RequestDto a Entidad (Usuario)
	@Mapping(target = "estudiosProfesional", source = "idEstudio", qualifiedByName = "idToEstudios")
	@Mapping(target = "rol", source = "rol", qualifiedByName = "idToUserRole")
	@Mapping(target = "passwordHash", source = "passwordHash")
	@Mapping(target = "historiasAtendidas", ignore = true)
	Usuario aDominio(UsuarioRequestDto dto);

	// De Entidad (Usuario) a ResponseDto
	@Mapping(target = "idEstudio", source = "estudiosProfesional", qualifiedByName = "estudiosToIds")
	@Mapping(target = "rol", source = "rol", qualifiedByName = "userRoleToDto")
	@Mapping(target = "historiasAtendidas", source = "historiasAtendidas", qualifiedByName = "historiaToDto")
	UsuarioResponseDto aDto(Usuario u);

	// ========== MÉTODOS DE CONVERSIÓN PARA ROLES ==========
	@Named("idToEstudios")
	default List<EstudiosProfesionales> idToEstudios(Long idEstudio) {
		if (idEstudio == null) {
			return null;
		}
		EstudiosProfesionales estudio = new EstudiosProfesionales();
		estudio.setIdEstudio(idEstudio);
		return List.of(estudio);
	}

	@Named("estudiosToIds")
	default List<Long> estudiosToIds(List<EstudiosProfesionales> estudios) {
		if (estudios == null || estudios.isEmpty()) {
			return null;
		}
		return estudios.stream()
				.map(EstudiosProfesionales::getIdEstudio)
				.collect(Collectors.toList());
	}

	@Named("idToUserRole")
	default Set<UserRole> idToUserRole(Set<Long> roleIds) {
		if (roleIds == null || roleIds.isEmpty()) {
			return null;
		}
		return roleIds.stream()
				.map(id -> {
					UserRole role = new UserRole();
					role.setId(id);
					return role;
				})
				.collect(Collectors.toSet());
	}

	@Named("userRoleToDto")
	default Set<UserRoleResponseDto> userRoleToDto(Set<UserRole> roles) {
		if (roles == null || roles.isEmpty()) {
			return null;
		}

		// Convertir cada UserRole a UserRoleResponseDto
		return roles.stream()
				.map(this::userRoleToResponseDto)
				.collect(Collectors.toSet());
	}

	@Named("historiaToDto")
	default List<HistoriaResponseDto> historiaToDto(List<Historia> roles) {
		if (roles == null || roles.isEmpty()) {
			return null;
		}

		// Convertir cada UserRole a UserRoleResponseDto
		return roles.stream()
				.map(this::historiaToResponseDto)
				.toList();
	}

	default UserRoleResponseDto userRoleToResponseDto(UserRole role) {
		if (role == null) {
			return null;
		}

		UserRoleResponseDto dto = new UserRoleResponseDto();

		// ID del UserRole
		dto.setId(role.getId());

		// Estado
		dto.setActivo(role.getActivo());

		// Usuario como lista (tu DTO tiene List<Long> usuarioId)
		dto.setUsuarioId(role.getUsuario().getIdUsuario());

		// Rol como lista (tu DTO tiene List<Long> roleId)
		if (role.getRole() != null) {
			List<Long> roleIds = new ArrayList<>();
			roleIds.add(role.getRole().getId());
			dto.setRoleId(roleIds);
		}

		// Si tu UserRole tiene más campos, agrégalos aquí:
		// Ejemplo: dto.setFechaCreacion(role.getFechaCreacion());
		// Ejemplo: dto.setFechaActualizacion(role.getFechaActualizacion());

		return dto;
	}

	default HistoriaResponseDto historiaToResponseDto(Historia historia) {
		if (historia == null) {
			return null;
		}
		UsuarioResponseDto usuario = new UsuarioResponseDto();
		usuario.setIdUsuario(historia.getProfesional().getIdUsuario());
		usuario.setUsername(historia.getProfesional().getUsername());

		TipoHistoriaResponseDto tipohistoria = new TipoHistoriaResponseDto();
		tipohistoria.setId(historia.getTipoHistoria().getId());
		tipohistoria.setNombre(historia.getTipoHistoria().getNombre());

		return HistoriaResponseDto.builder()
				.id(historia.getId())
				.pacienteId(
						historia.getPaciente() != null
								? historia.getPaciente().getId()
								: null)
				.profesionalId(usuario)
				.tipoHistoriaId(tipohistoria)
				.fechaAtencion(historia.getFechaAtencion())
				.estado(historia.getEstado())
				.observacionGeneral(historia.getObservacionGeneral())
				.build();
	}

}