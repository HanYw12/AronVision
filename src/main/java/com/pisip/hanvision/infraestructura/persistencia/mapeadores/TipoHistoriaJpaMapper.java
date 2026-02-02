package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import java.util.ArrayList;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoDetalleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoHistoriaJpa;

@Mapper(componentModel = "spring")
public interface TipoHistoriaJpaMapper {

    /*
     * =========================
     * JPA -> DOMINIO (BASE)
     * =========================
     * Evitamos mapear historias/detalles completos para no caer en ciclos y LAZY.
     */
    @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "historias", ignore = true)
    TipoHistoria toDomain(TipoHistoriaJpa entity);

    /*
     * =========================
     * DOMINIO -> JPA (BASE)
     * =========================
     * Igual: no metemos listas por defecto.
     */
    @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "historias", ignore = true)
    TipoHistoriaJpa toEntityJpa(TipoHistoria domain);

    /*
     * =========================
     * OPCIONAL: “FULL” (si tú decides usarlo)
     * =========================
     * Este sí trae detalles pero NO trae historias (para evitar explosión).
     */
    // Con relaciones controladas
    default TipoHistoria toDomainWithRelaciones(TipoHistoriaJpa entity) {
        if (entity == null)
            return null;

        TipoHistoria th = new TipoHistoria();
        th.setId(entity.getId());
        th.setCodigo(entity.getCodigo());
        th.setNombre(entity.getNombre());
        th.setDescripcion(entity.getDescripcion());
        th.setActivo(entity.isActivo());

        // ✅ detalles completos
        th.setDetalles(entity.getDetalles() == null ? new ArrayList<>()
                : entity.getDetalles().stream().map(this::tipoDetalleToDomain).toList());

        // ✅ historias LIGHT (evita ciclos)
        th.setHistorias(entity.getHistorias() == null ? new ArrayList<>()
                : entity.getHistorias().stream().map(this::historiaLightToDomain).toList());

        return th;
    }

    default TipoDetalle tipoDetalleToDomain(TipoDetalleJpa d) {
        if (d == null)
            return null;

        TipoDetalle td = new TipoDetalle();
        td.setId(d.getId());
        td.setCodigo(d.getCodigo());
        td.setLabel(d.getLabel());
        td.setTipoDato(d.getTipoDato());
        td.setRequerido(d.isRequerido());
        td.setOrden(d.getOrden());
        td.setOpcionesJson(d.getOpcionesJson());
        td.setActivo(d.isActivo());
        // NO seteamos td.setTipoHistoria(...) para evitar ciclo
        return td;
    }

    default Historia historiaLightToDomain(HistoriaJpa h) {
        if (h == null)
            return null;

        Historia dom = new Historia();
        dom.setId(h.getId());
        // si quieres algo más, agrega:
        // dom.setFechaAtencion(h.getFechaAtencion());
        // dom.setEstado(h.getEstado());
        return dom;
    }

    default TipoHistoriaJpa toEntityJpaWithDetalles(TipoHistoria domain) {
        if (domain == null)
            return null;

        TipoHistoriaJpa th = toEntityJpa(domain);
        // IMPORTANTE: setear detalles + backreference
        th.setDetalles(tipoDetallesToJpa(domain.getDetalles(), th));
        return th;
    }

    /*
     * =========================
     * HELPERS: TipoDetalle
     * =========================
     */
    default List<TipoDetalle> tipoDetallesToDomain(List<TipoDetalleJpa> detallesJpa) {
        if (detallesJpa == null)
            return new ArrayList<>();

        return detallesJpa.stream().map(d -> {
            TipoDetalle td = new TipoDetalle();
            td.setId(d.getId());
            td.setCodigo(d.getCodigo());
            td.setLabel(d.getLabel());
            td.setTipoDato(d.getTipoDato());
            td.setRequerido(d.isRequerido());
            td.setOrden(d.getOrden());
            td.setOpcionesJson(d.getOpcionesJson());
            td.setActivo(d.isActivo());

            // NO seteamos td.setTipoHistoria(...) para evitar ciclo.
            // Si quieres, puedes dejar solo id:
            // TipoHistoria th = new TipoHistoria(); th.setId(d.getTipoHistoria().getId());
            // td.setTipoHistoria(th);

            return td;
        }).toList();
    }

    default List<TipoDetalleJpa> tipoDetallesToJpa(List<TipoDetalle> detalles, TipoHistoriaJpa padre) {
        if (detalles == null)
            return new ArrayList<>();

        return detalles.stream().map(d -> {
            TipoDetalleJpa jpa = new TipoDetalleJpa();
            jpa.setId(d.getId());
            jpa.setTipoHistoria(padre); // ✅ CLAVE: FK NOT NULL
            jpa.setCodigo(d.getCodigo());
            jpa.setLabel(d.getLabel());
            jpa.setTipoDato(d.getTipoDato());
            jpa.setRequerido(d.isRequerido());
            jpa.setOrden(d.getOrden());
            jpa.setOpcionesJson(d.getOpcionesJson());
            jpa.setActivo(d.getActivo());
            return jpa;
        }).toList();
    }

    /*
     * =========================
     * EXTRA: si en algún punto usas MapStruct directo con listas,
     * te aseguras de setear el back-reference al final.
     * (Esto aplica SOLO si NO ignoras detalles en toEntityJpa)
     * =========================
     */
    @AfterMapping
    default void fixBackReference(@MappingTarget TipoHistoriaJpa entity) {
        if (entity.getDetalles() != null) {
            for (TipoDetalleJpa d : entity.getDetalles()) {
                d.setTipoHistoria(entity);
            }
        }
    }

    /*
     * =========================
     * Si necesitas mapear historias, hazlo “light” (solo id)
     * para no causar ciclos ni cargar LAZY.
     * =========================
     */
    default List<Historia> historiasToDomainIds(List<HistoriaJpa> historiasJpa) {
        if (historiasJpa == null)
            return new ArrayList<>();
        return historiasJpa.stream().map(h -> {
            Historia dom = new Historia();
            dom.setId(h.getId());
            return dom;
        }).toList();
    }
}
