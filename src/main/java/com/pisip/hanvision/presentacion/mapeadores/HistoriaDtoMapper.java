package com.pisip.hanvision.presentacion.mapeadores;

import java.util.ArrayList;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.HistoriaRequestDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaDetalleResponseDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaResponseDto;

@Mapper(componentModel = "spring")
public interface HistoriaDtoMapper {

    // =========================
    // Request -> Dominio
    // =========================
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "paciente", expression = "java(usuarioDesdeId(dto.getPacienteId()))")
    @Mapping(target = "profesional", expression = "java(usuarioDesdeId(dto.getProfesionalId()))")
    @Mapping(target = "tipoHistoria", expression = "java(tipoHistoriaDesdeId(dto.getTipoHistoriaId()))")
    @Mapping(target = "detalles", expression = "java(detallesRequestADominio(dto.getDetalles()))")
    Historia aDominio(HistoriaRequestDto dto);

    // =========================
    // Dominio -> Response
    // =========================
    @Mapping(target = "pacienteId", expression = "java(idUsuario(h.getPaciente()))")
    @Mapping(target = "profesionalId", expression = "java(idUsuario(h.getProfesional()))")
    @Mapping(target = "tipoHistoriaId", expression = "java(idTipoHistoria(h.getTipoHistoria()))")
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

    default TipoHistoria tipoHistoriaDesdeId(Long id) {
        if (id == null)
            return null;
        TipoHistoria th = new TipoHistoria();
        th.setId(id);
        return th;
    }

    default Long idUsuario(Usuario u) {
        return (u == null) ? null : u.getIdUsuario();
    }

    default Long idTipoHistoria(TipoHistoria th) {
        return (th == null) ? null : th.getId();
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
                td.setId(d.getTipoDetalleId());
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

            dto.setTipoDetalleId(d.getTipoDetalle() != null ? d.getTipoDetalle().getId() : null);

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