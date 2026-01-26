package com.uisrael.embutidos.infraestructura.presistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "orden_compra_detalle")
@Data
public class OrdenCompraDetalleJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idDetalle;

    @ManyToOne
    @JoinColumn(name = "orden_compra_id", nullable = false)
    private OrdenCompraJpa ordenCompra;

    @ManyToOne
    @JoinColumn(name = "producto_insumo_id", nullable = false)
    private ProductoInsumoJpa productoInsumo;

    @Column(nullable = false, precision = 12, scale = 4)
    private BigDecimal cantidadSolicitada;

    @Column(nullable = false, precision = 12, scale = 4)
    private BigDecimal costoUnitario;

    @Column(nullable = false, precision = 12, scale = 4)
    private BigDecimal subtotal;
}
