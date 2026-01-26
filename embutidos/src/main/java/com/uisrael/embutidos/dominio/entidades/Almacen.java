package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;

public class Almacen implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idAlmacen;
    private final String codigo;
    private final String nombre;
    private final String tipo;
    private final String direccion;
    private final boolean activo;

    public Almacen(long idAlmacen,
            String codigo,
            String nombre,
            String tipo,
            String direccion,
            boolean activo) {
        this.idAlmacen = idAlmacen;
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.direccion = direccion;
        this.activo = activo;
    }

    public long getIdAlmacen() {
        return idAlmacen;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDireccion() {
        return direccion;
    }

    public boolean isActivo() {
        return activo;
    }
}