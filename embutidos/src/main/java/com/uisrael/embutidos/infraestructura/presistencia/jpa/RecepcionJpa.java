package com.uisrael.embutidos.infraestructura.presistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Table(name = "recepcion")
@Data
public class RecepcionJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idRecepcion;

    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    // OC que se solicitó (planificada)
    @ManyToOne
    @JoinColumn(name = "orden_compra_solicitada_id", nullable = false)
    private OrdenCompraJpa ordenCompraSolicitada;

    // OC que se registra como recibida (para trazabilidad/ajustes)
    @ManyToOne
    @JoinColumn(name = "orden_compra_recibida_id", nullable = false)
    private OrdenCompraJpa ordenCompraRecibida;

    @ManyToOne
    @JoinColumn(name = "almacen_id", nullable = false)
    private AlmacenJpa almacen;

    @Column(nullable = false)
    private LocalDateTime fechaRecepcion;

    @Column(nullable = false, length = 20)
    private String estado;

    @Column(length = 250)
    private String observacion;

    // Si luego creas recepcion_detalle:
    @OneToMany(mappedBy = "recepcion")
    private List<RecepcionDetalleJpa> detalles;
}
