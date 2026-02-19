package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaJpa;
import com.pisip.hanvision.presentacion.dto.request.PersonaRequestDto;
import com.pisip.hanvision.presentacion.dto.request.TipoHistoriaRequestDto;
import com.pisip.hanvision.presentacion.dto.request.UsuarioRequestDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.PersonaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoHistoriaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;

@Mapper(componentModel = "spring")
public interface PersonaDtoMapper {

    Persona aDominio(PersonaRequestDto dto);

    // ------------------------------
    // Mapear Dominio a DTO de respuesta
    // ------------------------------
    @Mapping(target = "historias", source = "historias", qualifiedByName = "historiasJpaToDomain")
    PersonaResponseDto aDto(Persona menu);

    @Named("historiasJpaToDomain")
    default HistoriaResponseDto historiasJpaToDomain(Historia jpa) {
        if (jpa == null)
            return null;

        HistoriaResponseDto historia = new HistoriaResponseDto();
        historia.setId(jpa.getId());
        UsuarioResponseDto usuario = new UsuarioResponseDto();
        usuario.setUsername(jpa.getProfesional().getUsername());
        usuario.setIdUsuario(jpa.getProfesional().getIdUsuario());
        historia.setProfesionalId(usuario);
        TipoHistoriaResponseDto tipoHistoria = new TipoHistoriaResponseDto();
        tipoHistoria.setId(jpa.getTipoHistoria().getId());
        tipoHistoria.setNombre(jpa.getTipoHistoria().getNombre());
        historia.setTipoHistoriaId(tipoHistoria);
        historia.setFechaAtencion(jpa.getFechaAtencion());
        historia.setEstado(jpa.getEstado());
        historia.setObservacionGeneral(jpa.getObservacionGeneral());
        // Solo asignar ID, no todo el objeto
        return historia;
    }
}
