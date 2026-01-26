package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;
import java.math.BigDecimal;

public class OrdenCompraDetalle implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idDetalle;
    private final OrdenCompra ordenCompra;
    private final ProductoInsumo productoInsumo;
    private final BigDecimal cantidadSolicitada;
    private final BigDecimal costoUnitario;
    private final BigDecimal subtotal;

    public OrdenCompraDetalle(long idDetalle,
            OrdenCompra ordenCompra,
            ProductoInsumo productoInsumo,
            BigDecimal cantidadSolicitada,
            BigDecimal costoUnitario,
            BigDecimal subtotal) {
        this.idDetalle = idDetalle;
        this.ordenCompra = ordenCompra;
        this.productoInsumo = productoInsumo;
        this.cantidadSolicitada = cantidadSolicitada;
        this.costoUnitario = costoUnitario;
        this.subtotal = subtotal;
    }

    public long getIdDetalle() {
        return idDetalle;
    }

    public OrdenCompra getOrdenCompra() {
        return ordenCompra;
    }

    public ProductoInsumo getProductoInsumo() {
        return productoInsumo;
    }

    public BigDecimal getCantidadSolicitada() {
        return cantidadSolicitada;
    }

    public BigDecimal getCostoUnitario() {
        return costoUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }
}