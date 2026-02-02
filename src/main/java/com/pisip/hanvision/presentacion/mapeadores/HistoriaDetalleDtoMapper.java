package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.presentacion.dto.request.HistoriaDetalleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaDetalleResponseDto;

@Mapper(componentModel = "spring")
public interface HistoriaDetalleDtoMapper {

    @Mapping(target = "historia", expression = "java(historiaDesdeId(dto.getHistoriaId()))")
    @Mapping(target = "tipoDetalle", expression = "java(tipoDetalleDesdeId(dto.getTipoDetalleId()))")
    HistoriaDetalle aDominio(HistoriaDetalleRequestDto dto);

    @Mapping(source = "historia.id", target = "historiaId")
    @Mapping(source = "tipoDetalle.id", target = "tipoDetalleId")
    HistoriaDetalleResponseDto aDto(HistoriaDetalle hd);

    // Helpers
    default Historia historiaDesdeId(Long id) {
        if (id == null) return null;
        Historia h = new Historia();
        h.setId(id);
        return h;
    }

    default TipoDetalle tipoDetalleDesdeId(Long id) {
        if (id == null) return null;
        TipoDetalle td = new TipoDetalle();
        td.setId(id);
        return td;
    }
}