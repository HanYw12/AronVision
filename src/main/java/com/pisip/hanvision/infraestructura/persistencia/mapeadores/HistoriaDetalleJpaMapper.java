package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaDetalleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoDetalleJpa;

@Mapper(componentModel = "spring")
public interface HistoriaDetalleJpaMapper {

    // JPA -> Dominio
    @Mapping(target = "historia", expression = "java(historiaDesdeId(entity.getHistoria() != null ? entity.getHistoria().getId() : null))")
    @Mapping(target = "tipoDetalle", expression = "java(tipoDetalleDesdeId(entity.getTipoDetalle() != null ? entity.getTipoDetalle().getId() : null))")
    HistoriaDetalle toDomain(HistoriaDetalleJpa entity);

    // Dominio -> JPA
    @Mapping(target = "historia", expression = "java(historiaJpaDesdeId(domain.getHistoria() != null ? domain.getHistoria().getId() : null))")
    @Mapping(target = "tipoDetalle", expression = "java(tipoDetalleJpaDesdeId(domain.getTipoDetalle() != null ? domain.getTipoDetalle().getId() : null))")
    HistoriaDetalleJpa toEntityJpa(HistoriaDetalle domain);

    // ===== Helpers (Dominio) =====
    default Historia historiaDesdeId(Long id) {
        if (id == null)
            return null;
        Historia h = new Historia();
        h.setId(id);
        return h;
    }

    default TipoDetalle tipoDetalleDesdeId(Long id) {
        if (id == null)
            return null;
        TipoDetalle td = new TipoDetalle();
        td.setId(id);
        return td;
    }

    // ===== Helpers (JPA) =====
    default HistoriaJpa historiaJpaDesdeId(Long id) {
        if (id == null)
            return null;
        HistoriaJpa h = new HistoriaJpa();
        h.setId(id);
        return h;
    }

    default TipoDetalleJpa tipoDetalleJpaDesdeId(Long id) {
        if (id == null)
            return null;
        TipoDetalleJpa td = new TipoDetalleJpa();
        td.setId(id);
        return td;
    }
}