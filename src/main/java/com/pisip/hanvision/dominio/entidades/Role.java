package com.pisip.hanvision.dominio.entidades;

public class Role {

    private Long id;
    private String nombre;
    private Boolean activo;

    public Role() {
    }

    public Role(Long id, String nombre, Boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setactivo(Boolean activo) {
        this.activo = activo;
    }
}