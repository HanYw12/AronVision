package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MovimientoInventario implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idMovimiento;
    private final Almacen almacen;
    private final ProductoInsumo productoInsumo;
    private final String tipo;
    private final BigDecimal cantidad;
    private final BigDecimal costoUnitario;
    private final String referenciaTipo;
    private final long referenciaId;
    private final LocalDateTime fechaMovimiento;
    private final String observacion;

    public MovimientoInventario(long idMovimiento,
            Almacen almacen,
            ProductoInsumo productoInsumo,
            String tipo,
            BigDecimal cantidad,
            BigDecimal costoUnitario,
            String referenciaTipo,
            long referenciaId,
            LocalDateTime fechaMovimiento,
            String observacion) {
        this.idMovimiento = idMovimiento;
        this.almacen = almacen;
        this.productoInsumo = productoInsumo;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.costoUnitario = costoUnitario;
        this.referenciaTipo = referenciaTipo;
        this.referenciaId = referenciaId;
        this.fechaMovimiento = fechaMovimiento;
        this.observacion = observacion;
    }

    public long getIdMovimiento() {
        return idMovimiento;
    }

    public Almacen getAlmacen() {
        return almacen;
    }

    public ProductoInsumo getProductoInsumo() {
        return productoInsumo;
    }

    public String getTipo() {
        return tipo;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public BigDecimal getCostoUnitario() {
        return costoUnitario;
    }

    public String getReferenciaTipo() {
        return referenciaTipo;
    }

    public long getReferenciaId() {
        return referenciaId;
    }

    public LocalDateTime getFechaMovimiento() {
        return fechaMovimiento;
    }

    public String getObservacion() {
        return observacion;
    }
}