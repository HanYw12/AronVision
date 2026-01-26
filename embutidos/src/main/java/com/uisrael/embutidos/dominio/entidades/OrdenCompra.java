package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDate;

public class OrdenCompra implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idOrdenCompra;
    private final String numero;
    private final Proveedor proveedor;
    private final LocalDate fechaEmision;
    private final LocalDate fechaEntregaEstimada;
    private final String estado;
    private final String observacion;

    public OrdenCompra(long idOrdenCompra,
            String numero,
            Proveedor proveedor,
            LocalDate fechaEmision,
            LocalDate fechaEntregaEstimada,
            String estado,
            String observacion) {
        this.idOrdenCompra = idOrdenCompra;
        this.numero = numero;
        this.proveedor = proveedor;
        this.fechaEmision = fechaEmision;
        this.fechaEntregaEstimada = fechaEntregaEstimada;
        this.estado = estado;
        this.observacion = observacion;
    }

    public long getIdOrdenCompra() {
        return idOrdenCompra;
    }

    public String getNumero() {
        return numero;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public LocalDate getFechaEntregaEstimada() {
        return fechaEntregaEstimada;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservacion() {
        return observacion;
    }
}