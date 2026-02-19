package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.PersonaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UserRoleJpa;

@Mapper(componentModel = "spring")
public interface PersonaJpaMapper {

    @Mapping(target = "historias", source = "historias", qualifiedByName = "historiasJpaToDomain")
    Persona toDomain(PersonaJpa entity);

    PersonaJpa toEntityJpa(Persona domain);

    @Named("historiasJpaToDomain")
    default Historia historiasJpaToDomain(HistoriaJpa jpa) {
        if (jpa == null)
            return null;

        Historia historia = new Historia();
        historia.setId(jpa.getId());
        Usuario usuario = new Usuario();
        usuario.setUsername(jpa.getProfesional().getUsername());
        usuario.setIdUsuario(jpa.getProfesional().getIdUsuario());
        historia.setProfesional(usuario);
        TipoHistoria tipoHistoria = new TipoHistoria();
        tipoHistoria.setId(jpa.getTipoHistoria().getId());
        tipoHistoria.setNombre(jpa.getTipoHistoria().getNombre());
        historia.setTipoHistoria(tipoHistoria);
        historia.setFechaAtencion(jpa.getFechaAtencion());
        historia.setEstado(jpa.getEstado());
        historia.setObservacionGeneral(jpa.getObservacionGeneral());
        // Solo asignar ID, no todo el objeto
        return historia;
    }
    // default Set<UserRole> historiasJpaToDomain(List<Hi> userRolesJpa) {
    // if (userRolesJpa == null || userRolesJpa.isEmpty()) {
    // return null;
    // }
    // return userRolesJpa.stream()
    // .map(userRoleJpa -> {
    // UserRole role = new UserRole();
    // role.setId(userRoleJpa.getId());
    // role.setActivo(userRoleJpa.getActivo());

    // // Crear y configurar Role
    // Role domainRole = new Role();
    // domainRole.setId(userRoleJpa.getRole().getId());
    // domainRole.setNombre(userRoleJpa.getRole().getNombre());
    // // Agregar más campos si existen
    // role.setRole(domainRole);

    // // Crear y configurar Usuario
    // Usuario usuario = new Usuario();
    // usuario.setIdUsuario(userRoleJpa.getUser().getIdUsuario());
    // usuario.setUsername(userRoleJpa.getUser().getUsername());
    // // Agregar más campos si existen
    // role.setUsuario(usuario);

    // return role;
    // })
    // .collect(Collectors.toSet());
    // }
}