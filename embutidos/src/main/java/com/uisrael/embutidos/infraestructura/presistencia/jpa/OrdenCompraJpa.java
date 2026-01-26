package com.uisrael.embutidos.infraestructura.presistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "orden_compra")
@Data
public class OrdenCompraJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idOrdenCompra;

    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    @ManyToOne
    @JoinColumn(name = "proveedor_id", nullable = false)
    private ProveedorJpa proveedor;

    @Column(nullable = false)
    private LocalDate fechaEmision;

    private LocalDate fechaEntregaEstimada;

    @Column(nullable = false, length = 20)
    private String estado;

    @Column(length = 250)
    private String observacion;

    // Opcional: detalle
    @OneToMany(mappedBy = "ordenCompra")
    private List<OrdenCompraDetalleJpa> detalles;
}
