package com.uisrael.embutidos.dominio.entidades;

import java.io.Serializable;
import java.math.BigDecimal;

public class ProductoInsumo implements Serializable {

    private static final long serialVersionUID = 1L;

    private final long idProductoInsumo;
    private final String codigo;
    private final String nombre;
    private final String unidadMedida;
    private final BigDecimal costoReferencial;
    private final boolean perecible;
    private final boolean activo;

    public ProductoInsumo(long idProductoInsumo,
            String codigo,
            String nombre,
            String unidadMedida,
            BigDecimal costoReferencial,
            boolean perecible,
            boolean activo) {
        this.idProductoInsumo = idProductoInsumo;
        this.codigo = codigo;
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.costoReferencial = costoReferencial;
        this.perecible = perecible;
        this.activo = activo;
    }

    public long getIdProductoInsumo() {
        return idProductoInsumo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public BigDecimal getCostoReferencial() {
        return costoReferencial;
    }

    public boolean isPerecible() {
        return perecible;
    }

    public boolean isActivo() {
        return activo;
    }
}