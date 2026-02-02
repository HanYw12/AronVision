package com.pisip.hanvision.presentacion.mapeadores;

import java.util.ArrayList;
import java.util.List;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.presentacion.dto.request.TipoDetalleRequestDto;
import com.pisip.hanvision.presentacion.dto.request.TipoHistoriaRequestDto;
import com.pisip.hanvision.presentacion.dto.response.TipoDetalleResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoHistoriaResponseDto;

@Mapper(componentModel = "spring")
public interface TipoHistoriaDtoMapper {

    /*
     * =========================
     * REQUEST → DOMINIO
     * =========================
     */
    default TipoHistoria aDominio(TipoHistoriaRequestDto dto) {
        if (dto == null)
            return null;

        TipoHistoria th = new TipoHistoria();
        th.setCodigo(dto.getCodigo());
        th.setNombre(dto.getNombre());
        th.setDescripcion(dto.getDescripcion());
        th.setActivo(dto.isActivo());

        // 🔹 Detalles
        th.setDetalles(detallesRequestADominio(dto.getDetalles(), th));

        return th;
    }

    /*
     * =========================
     * DOMINIO → RESPONSE
     * =========================
     */
    default TipoHistoriaResponseDto aDto(TipoHistoria th) {
        if (th == null)
            return null;

        TipoHistoriaResponseDto dto = new TipoHistoriaResponseDto();
        dto.setId(th.getId());
        dto.setCodigo(th.getCodigo());
        dto.setNombre(th.getNombre());
        dto.setDescripcion(th.getDescripcion());
        dto.setActivo(th.getActivo());

        // 🔹 Detalles
        dto.setDetalles(detallesDominioADto(th.getDetalles()));

        return dto;
    }

    /*
     * =========================
     * HELPERS: DETALLES
     * =========================
     */
    default List<TipoDetalle> detallesRequestADominio(
            List<TipoDetalleRequestDto> detalles,
            TipoHistoria padre) {

        if (detalles == null)
            return new ArrayList<>();

        return detalles.stream().map(d -> {
            TipoDetalle td = new TipoDetalle();
            td.setCodigo(d.getCodigo());
            td.setLabel(d.getLabel());
            td.setTipoDato(d.getTipoDato());
            td.setRequerido(d.isRequerido());
            td.setOrden(d.getOrden());
            td.setOpcionesJson(d.getOpcionesJson());
            td.setActivo(d.isActivo());

            // 🔴 Back-reference SOLO en dominio
            td.setTipoHistoria(padre);

            return td;
        }).toList();
    }

    default List<TipoDetalleResponseDto> detallesDominioADto(List<TipoDetalle> detalles) {
        if (detalles == null)
            return new ArrayList<>();

        return detalles.stream().map(d -> {
            TipoDetalleResponseDto dto = new TipoDetalleResponseDto();
            dto.setId(d.getId());
            dto.setCodigo(d.getCodigo());
            dto.setLabel(d.getLabel());
            dto.setTipoDato(d.getTipoDato());
            dto.setRequerido(d.isRequerido());
            dto.setOrden(d.getOrden());
            dto.setOpcionesJson(d.getOpcionesJson());
            dto.setActivo(d.getActivo());

            // Solo ID, nunca el objeto completo
            if (d.getTipoHistoria() != null) {
                dto.setTipoHistoria(d.getTipoHistoria().getId());
            }

            return dto;
        }).toList();
    }
}
