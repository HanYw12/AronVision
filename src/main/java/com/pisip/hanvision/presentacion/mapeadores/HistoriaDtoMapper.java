package com.pisip.hanvision.presentacion.mapeadores;

import java.util.ArrayList;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.HistoriaRequestDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaDetalleResponseDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoDetalleResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoHistoriaResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;

@Mapper(componentModel = "spring")
public interface HistoriaDtoMapper {

    // =========================
    // Request -> Dominio
    // =========================
    @Mapping(target = "paciente", expression = "java(personaDesdeId(dto.getPacienteId()))")
    @Mapping(target = "profesional", expression = "java(usuarioDesdeId(dto.getProfesionalId()))")
    @Mapping(target = "tipoHistoria", expression = "java(tipoHistoriaDesdeId(dto.getTipoHistoriaId()))")
    @Mapping(target = "detalles", expression = "java(detallesRequestADominio(dto.getDetalles()))")
    Historia aDominio(HistoriaRequestDto dto);

    // =========================
    // Dominio -> Response
    // =========================
    @Mapping(target = "pacienteId", source = "paciente")
    @Mapping(target = "profesionalId", source = "profesional", qualifiedByName = "idUsuario")
    @Mapping(target = "tipoHistoriaId", source = "tipoHistoria  ", qualifiedByName = "idTipoHistoria")
    @Mapping(target = "detalles", expression = "java(detallesDominioADto(h.getDetalles()))")
    HistoriaResponseDto aDto(Historia h);

    // ==========================================
    // Helpers
    // ==========================================
    default Usuario usuarioDesdeId(Long id) {
        if (id == null)
            return null;
        Usuario u = new Usuario();
        u.setIdUsuario(id);
        return u;
    }

    default Persona personaDesdeId(Long id) {
        if (id == null)
            return null;
        Persona u = new Persona();
        u.setId(id);
        return u;
    }

    default TipoHistoria tipoHistoriaDesdeId(Long id) {
        if (id == null)
            return null;
        TipoHistoria th = new TipoHistoria();
        th.setId(id);
        return th;
    }

    @Named("idUsuario")
    default UsuarioResponseDto idUsuario(Usuario u) {
        UsuarioResponseDto usuario = new UsuarioResponseDto();
        usuario.setIdUsuario(u.getIdUsuario());
        usuario.setUsername(u.getUsername());
        return usuario;
    }

    default Long idPersona(Persona u) {
        return (u == null) ? null : u.getId();
    }

    @Named("idTipoHistoria")
    default TipoHistoriaResponseDto idTipoHistoria(TipoHistoria th) {
        TipoHistoriaResponseDto tipoHistoriaResponseDto = new TipoHistoriaResponseDto();
        tipoHistoriaResponseDto.setId(th.getId());
        tipoHistoriaResponseDto.setNombre(th.getNombre());
        tipoHistoriaResponseDto.setCodigo(th.getCodigo());
        tipoHistoriaResponseDto.setActivo(th.getActivo());

        return tipoHistoriaResponseDto;
    }

    /**
     * IMPORTANTE:
     * Este método debe existir con ESTE NOMBRE para evitar tu error de compilación.
     * (porque tu Impl lo está llamando)
     */
    default List<HistoriaDetalle> detallesRequestADominio(List<HistoriaDetalleResponseDto> detallesDto) {
        if (detallesDto == null)
            return new ArrayList<>();

        List<HistoriaDetalle> lista = new ArrayList<>();
        for (HistoriaDetalleResponseDto d : detallesDto) {
            HistoriaDetalle hd = new HistoriaDetalle();
            hd.setId(d.getId());

            // multi-columna
            hd.setValorTexto(d.getValorTexto());
            hd.setValorNumero(d.getValorNumero());
            hd.setValorFecha(d.getValorFecha());
            hd.setValorBool(d.getValorBool());
            hd.setValorJson(d.getValorJson());
            hd.setCreatedAt(d.getCreatedAt());

            if (d.getTipoDetalleId() != null) {
                TipoDetalle td = new TipoDetalle();
                td.setId(d.getTipoDetalleId().getId());
                td.setLabel(d.getTipoDetalleId().getLabel());
                td.setTipoDato(d.getTipoDetalleId().getTipoDato());
                hd.setTipoDetalle(td);
            }

            lista.add(hd);
        }
        return lista;
    }

    default List<HistoriaDetalleResponseDto> detallesDominioADto(List<HistoriaDetalle> detalles) {
        if (detalles == null)
            return new ArrayList<>();

        List<HistoriaDetalleResponseDto> lista = new ArrayList<>();
        for (HistoriaDetalle d : detalles) {
            HistoriaDetalleResponseDto dto = new HistoriaDetalleResponseDto();
            dto.setId(d.getId());

            if (d.getTipoDetalle() != null) {
                TipoDetalleResponseDto td = new TipoDetalleResponseDto();
                td.setId(d.getTipoDetalle().getId());
                td.setLabel(d.getTipoDetalle().getLabel());
                td.setTipoDato(d.getTipoDetalle().getTipoDato());
                dto.setTipoDetalleId(td);
            }
            dto.setValorTexto(d.getValorTexto());
            dto.setValorNumero(d.getValorNumero());
            dto.setValorFecha(d.getValorFecha());
            dto.setValorBool(d.getValorBool());
            dto.setValorJson(d.getValorJson());
            dto.setCreatedAt(d.getCreatedAt());

            lista.add(dto);
        }
        return lista;
    }
}