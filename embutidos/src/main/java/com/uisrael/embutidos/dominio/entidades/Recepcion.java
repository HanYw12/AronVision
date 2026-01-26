package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Recepcion implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idRecepcion;
    private final String numero;
    private final OrdenCompra ordenCompraSolicitada;
    private final OrdenCompra ordenCompraRecibida;
    private final Almacen almacen;
    private final LocalDateTime fechaRecepcion;
    private final String estado;
    private final String observacion;

    public Recepcion(long idRecepcion,
            String numero,
            OrdenCompra ordenCompraSolicitada,
            OrdenCompra ordenCompraRecibida,
            Almacen almacen,
            LocalDateTime fechaRecepcion,
            String estado,
            String observacion) {
        this.idRecepcion = idRecepcion;
        this.numero = numero;
        this.ordenCompraSolicitada = ordenCompraSolicitada;
        this.ordenCompraRecibida = ordenCompraRecibida;
        this.almacen = almacen;
        this.fechaRecepcion = fechaRecepcion;
        this.estado = estado;
        this.observacion = observacion;
    }

    public long getIdRecepcion() {
        return idRecepcion;
    }

    public String getNumero() {
        return numero;
    }

    public OrdenCompra getOrdenCompraSolicitada() {
        return ordenCompraSolicitada;
    }

    public OrdenCompra getOrdenCompraRecibida() {
        return ordenCompraRecibida;
    }

    public Almacen getAlmacen() {
        return almacen;
    }

    public LocalDateTime getFechaRecepcion() {
        return fechaRecepcion;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservacion() {
        return observacion;
    }
}