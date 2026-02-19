package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaDetalleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.HistoriaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.PersonaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoDetalleJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.TipoHistoriaJpa;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface HistoriaJpaMapper {

    /*
     * =========================
     * JPA → DOMINIO
     * =========================
     */
    @Mapping(target = "paciente", source = "paciente", qualifiedByName = "toPacienteDomain")
    @Mapping(source = "profesional", target = "profesional")
    @Mapping(source = "tipoHistoria", target = "tipoHistoria")
    @Mapping(source = "detalles", target = "detalles")
    Historia toDomain(HistoriaJpa entity);

    /*
     * =========================
     * DOMINIO → JPA
     * =========================
     * OJO: detalles NO se mapea aquí, porque necesitamos setear historia en cada
     * detalle.
     */
    @Mapping(source = "paciente", target = "paciente")
    @Mapping(source = "profesional", target = "profesional")
    @Mapping(source = "tipoHistoria", target = "tipoHistoria")
    @Mapping(target = "detalles", ignore = true)
    HistoriaJpa toEntityJpa(Historia domain);

    /*
     * =========================
     * AFTER MAPPING (DOMINIO → JPA)
     * =========================
     * Aquí se setea la lista de detalles con historia != null.
     */
    @AfterMapping
    default void afterToEntityJpa(Historia domain, @MappingTarget HistoriaJpa historiaJpa) {
        historiaJpa.setDetalles(detallesToJpa(domain.getDetalles(), historiaJpa));
    }

    /*
     * =========================
     * HELPERS: Usuario
     * =========================
     */
    default UsuarioJpa usuarioToJpa(Usuario usuario) {
        if (usuario == null || usuario.getIdUsuario() == null) {
            return null;
        }
        UsuarioJpa u = new UsuarioJpa();
        u.setIdUsuario(usuario.getIdUsuario());
        return u;
    }

    default Usuario usuarioToDomain(UsuarioJpa usuarioJpa) {
        if (usuarioJpa == null) {
            return null;
        }
        Usuario u = new Usuario();
        u.setIdUsuario(usuarioJpa.getIdUsuario());
        u.setUsername(usuarioJpa.getUsername());
        return u;
    }

    @Named("toPacienteDomain")
    default Persona idUsuario(PersonaJpa u) {
        Persona persona = new Persona();
        persona.setId(u.getId());
        persona.setNombres(u.getNombres());
        persona.setApellidos(u.getApellidos());
        return persona;
    }

    /*
     * =========================
     * HELPERS: TipoHistoria
     * =========================
     */
    default TipoHistoriaJpa tipoHistoriaToJpa(TipoHistoria tipo) {
        if (tipo == null || tipo.getId() == null) {
            return null;
        }
        TipoHistoriaJpa th = new TipoHistoriaJpa();
        th.setId(tipo.getId());
        return th;
    }

    default TipoHistoria tipoHistoriaToDomain(TipoHistoriaJpa jpa) {
        if (jpa == null) {
            return null;
        }
        TipoHistoria th = new TipoHistoria();
        th.setId(jpa.getId());
        th.setCodigo(jpa.getCodigo());
        th.setNombre(jpa.getNombre());
        th.setDescripcion(jpa.getDescripcion());
        th.setActivo(jpa.isActivo());
        return th;
    }

    /*
     * =========================
     * DETALLES (clave para evitar errores)
     * =========================
     */
    default List<HistoriaDetalleJpa> detallesToJpa(List<HistoriaDetalle> detalles, HistoriaJpa historia) {
        if (detalles == null) {
            return new ArrayList<>();
        }

        return detalles.stream().map(d -> {
            HistoriaDetalleJpa jpa = new HistoriaDetalleJpa();
            jpa.setId(d.getId());

            // ✅ CLAVE: NUNCA NULL (FK obligatorio)
            jpa.setHistoria(historia);

            jpa.setTipoDetalle(tipoDetalleToJpa(d.getTipoDetalle()));
            jpa.setValorTexto(d.getValorTexto());
            jpa.setValorNumero(d.getValorNumero());
            jpa.setValorFecha(d.getValorFecha());
            jpa.setValorBool(d.getValorBool());
            jpa.setValorJson(d.getValorJson());

            // ✅ Evita: not-null property references null -> createdAt
            if (d.getCreatedAt() != null) {
                jpa.setCreatedAt(d.getCreatedAt());
            } else {
                jpa.setCreatedAt(LocalDateTime.now());
            }

            return jpa;
        }).toList();
    }

    default List<HistoriaDetalle> detallesToDomain(List<HistoriaDetalleJpa> detalles) {
        if (detalles == null) {
            return new ArrayList<>();
        }

        return detalles.stream().map(d -> {
            HistoriaDetalle hd = new HistoriaDetalle();
            hd.setId(d.getId());
            hd.setTipoDetalle(tipoDetalleToDomain(d.getTipoDetalle())); // ✅ recomendado
            hd.setValorTexto(d.getValorTexto());
            hd.setValorNumero(d.getValorNumero());
            hd.setValorFecha(d.getValorFecha());
            hd.setValorBool(d.getValorBool());
            hd.setValorJson(d.getValorJson());
            hd.setCreatedAt(d.getCreatedAt());
            return hd;
        }).toList();
    }

    /*
     * =========================
     * TipoDetalle helper
     * =========================
     */
    default TipoDetalleJpa tipoDetalleToJpa(TipoDetalle td) {
        if (td == null || td.getId() == null) {
            return null;
        }
        TipoDetalleJpa jpa = new TipoDetalleJpa();
        jpa.setId(td.getId());
        return jpa;
    }

    default TipoDetalle tipoDetalleToDomain(TipoDetalleJpa jpa) {
        if (jpa == null) {
            return null;
        }
        TipoDetalle td = new TipoDetalle();
        td.setId(jpa.getId());
        td.setCodigo(jpa.getCodigo());
        td.setLabel(jpa.getLabel());
        td.setTipoDato(jpa.getTipoDato());
        td.setRequerido(jpa.isRequerido());
        td.setOrden(jpa.getOrden());
        td.setActivo(jpa.isActivo());
        return td;
    }
}
