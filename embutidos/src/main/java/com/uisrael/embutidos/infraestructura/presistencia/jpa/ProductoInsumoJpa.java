package com.uisrael.embutidos.infraestructura.presistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "producto_insumo")
@Data
public class ProductoInsumoJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idProductoInsumo;

    @Column(nullable = false, unique = true, length = 30)
    private String codigo;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 10)
    private String unidadMedida;

    @Column(nullable = false, precision = 12, scale = 4)
    private BigDecimal costoReferencial;

    @Column(nullable = false)
    private boolean perecible;

    @Column(nullable = false)
    private boolean activo;

    // Si quieres, relación opcional con detalles de OC
    @OneToMany(mappedBy = "productoInsumo")
    private List<OrdenCompraDetalleJpa> detallesOrdenCompra;
}
