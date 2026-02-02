package com.pisip.hanvision.presentacion.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.presentacion.dto.request.TipoDetalleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.TipoDetalleResponseDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TipoDetalleDtoMapper {

    @Mapping(target = "tipoHistoria", expression = "java(tipoHistoriaDesdeId(dto.getTipoHistoria()))")
    @Mapping(target = "historiaDetalles", ignore = true) // no lo mandes desde request
    TipoDetalle aDominio(TipoDetalleRequestDto dto);

    @Mapping(target = "tipoHistoria", expression = "java(idDesdeTipoHistoria(td.getTipoHistoria()))")
    TipoDetalleResponseDto aDto(TipoDetalle td);

    // ✅ Long -> TipoHistoria
    default TipoHistoria tipoHistoriaDesdeId(Long id) {
        if (id == null)
            return null;
        TipoHistoria th = new TipoHistoria();
        th.setId(id); // o setIdTipoHistoria(...) según tu clase
        return th;
    }

    // ✅ TipoHistoria -> Long (para response si lo necesitas)
    default Long idDesdeTipoHistoria(TipoHistoria th) {
        return th != null ? th.getId() : null; // ajusta getter/setter si se llaman diferente
    }
}
