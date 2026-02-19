package com.pisip.hanvision.presentacion.mapeadores;

import java.util.ArrayList;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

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

    // @Mapping(target = "detalles", source = "detalles")
    // @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "detalles", source = "detalles", qualifiedByName = "detallesToDetalles")
    @Mapping(target = "historias", ignore = true)
    TipoHistoria aDominio(TipoHistoriaRequestDto entity);

    @Named("detallesToDetalles")
    default List<TipoDetalle> detallesToDetalles(List<TipoDetalleRequestDto> detalles) {

        if (detalles == null) {
            return new ArrayList<>();
        }

        return detalles.stream().map(d -> {
            TipoDetalle td = new TipoDetalle();
            td.setId(d.getId()); // IMPORTANTE para UPDATE
            td.setCodigo(d.getCodigo());
            td.setLabel(d.getLabel());
            td.setTipoDato(d.getTipoDato());
            td.setRequerido(d.isRequerido());
            td.setOrden(d.getOrden());
            td.setOpcionesJson(d.getOpcionesJson());
            td.setActivo(d.isActivo());
            return td;
        }).toList();
    }

    /**
     * =========================
     * POST-MAPPING
     * =========================
     */
    @AfterMapping
    default void setPadre(
            @MappingTarget TipoHistoria tipoHistoria) {

        if (tipoHistoria.getDetalles() != null) {
            tipoHistoria.getDetalles()
                    .forEach(d -> d.setTipoHistoria(tipoHistoria));
        }
    }

    @Mapping(target = "detalles", source = "detalles")
    @Mapping(target = "historias", ignore = true)
    TipoHistoriaResponseDto aDto(TipoHistoria domain);

    // default TipoHistoria aDominio(TipoHistoriaRequestDto dto) {
    // if (dto == null)
    // return null;

    // TipoHistoria th = new TipoHistoria();
    // th.setId(dto.getId());
    // th.setCodigo(dto.getCodigo());
    // th.setNombre(dto.getNombre());
    // th.setDescripcion(dto.getDescripcion());
    // th.setActivo(dto.isActivo());

    // // 🔹 Detalles
    // th.setDetalles(detallesRequestADominio(dto.getDetalles(), th));

    // return th;
    // }

    /*
     * =========================
     * DOMINIO → RESPONSE
     * =========================
     */
    // default TipoHistoriaResponseDto aDto(TipoHistoria th) {
    // if (th == null)
    // return null;

    // TipoHistoriaResponseDto dto = new TipoHistoriaResponseDto();
    // dto.setId(th.getId());
    // dto.setCodigo(th.getCodigo());
    // dto.setNombre(th.getNombre());
    // dto.setDescripcion(th.getDescripcion());
    // dto.setActivo(th.getActivo());

    // // 🔹 Detalles
    // dto.setDetalles(detallesDominioADto(th.getDetalles()));

    // return dto;
    // }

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
