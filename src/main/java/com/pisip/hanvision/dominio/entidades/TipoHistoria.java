package com.pisip.hanvision.dominio.entidades;

import java.util.ArrayList;
import java.util.List;

public class TipoHistoria {

    private Long id;
    private String codigo;
    private String nombre;
    private String usuario;
    private String descripcion;
    private boolean activo;
    private List<TipoDetalle> detalles = new ArrayList<>();
    private List<Historia> historias = new ArrayList<>();

    public TipoHistoria() {
    }

    public TipoHistoria(Long id, String codigo, String nombre, String descripcion, boolean activo, String usuario) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activo = activo;
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean getActivo() {
        return activo;
    }

    public List<TipoDetalle> getDetalles() {
        return detalles;
    }

    public List<Historia> getHistorias() {
        return historias;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void setDetalles(List<TipoDetalle> detalles) {
        this.detalles = (detalles != null) ? detalles : new ArrayList<>();
    }

    public void setHistorias(List<Historia> historias) {
        this.historias = (historias != null) ? historias : new ArrayList<>();
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
