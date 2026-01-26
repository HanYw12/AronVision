package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;

public class Proveedor implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idProveedor;
    private final String ruc;
    private final String razonSocial;
    private final String telefono;
    private final String email;
    private final String direccion;
    private final boolean aprobado;

    public Proveedor(long idProveedor,
            String ruc,
            String razonSocial,
            String telefono,
            String email,
            String direccion,
            boolean aprobado) {
        this.idProveedor = idProveedor;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.aprobado = aprobado;
    }

    public long getIdProveedor() {
        return idProveedor;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }

    public boolean isAprobado() {
        return aprobado;
    }
}
