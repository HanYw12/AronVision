package com.pisip.hanvision.dominio.entidades;

import java.util.ArrayList;
import java.util.List;

public class TipoDetalle {

    private Long id;

    private TipoHistoria tipoHistoria;

    private String codigo;
    private String label;
    private String tipoDato;

    private boolean requerido = false;
    private Integer orden = 0;

    // // JSON como String (para SELECT/MULTISELECT)
    private String opcionesJson;

    private boolean activo;

    // Relación inversa (DOMINIO, no JPA)
    private List<HistoriaDetalle> historiaDetalles = new ArrayList<>();

    public TipoDetalle() {
    }

    public TipoDetalle(
            Long id,
            TipoHistoria tipoHistoria,
            String codigo,
            String label,
            String tipoDato,
            boolean requerido,
            Integer orden,
            String opcionesJson,
            boolean activo) {
        this.id = id;
        this.tipoHistoria = tipoHistoria;
        this.codigo = codigo;
        this.label = label;
        this.tipoDato = tipoDato;
        this.requerido = requerido;
        this.orden = (orden != null) ? orden : 0;
        this.opcionesJson = opcionesJson;
        this.activo = activo;
    }

    // Constructor típico para crear (sin id)
    public TipoDetalle(
            TipoHistoria tipoHistoria,
            String codigo,
            String label,
            String tipoDato) {
        this.tipoHistoria = tipoHistoria;
        this.codigo = codigo;
        this.label = label;
        this.tipoDato = tipoDato;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public TipoHistoria getTipoHistoria() {
        return tipoHistoria;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getLabel() {
        return label;
    }

    public String getTipoDato() {
        return tipoDato;
    }

    public boolean isRequerido() {
        return requerido;
    }

    public Integer getOrden() {
        return orden;
    }

    public String getOpcionesJson() {
        return opcionesJson;
    }

    public boolean getActivo() {
        return activo;
    }

    public List<HistoriaDetalle> getHistoriaDetalles() {
        return historiaDetalles;
    }

    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setTipoHistoria(TipoHistoria tipoHistoria) {
        this.tipoHistoria = tipoHistoria;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setTipoDato(String tipoDato) {
        this.tipoDato = tipoDato;
    }

    public void setRequerido(boolean requerido) {
        this.requerido = requerido;
    }

    public void setOrden(Integer orden) {
        this.orden = (orden != null) ? orden : 0;
    }

    public void setOpcionesJson(String opcionesJson) {
        this.opcionesJson = opcionesJson;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void setHistoriaDetalles(List<HistoriaDetalle> historiaDetalles) {
        this.historiaDetalles = (historiaDetalles != null) ? historiaDetalles : new ArrayList<>();
    }
}