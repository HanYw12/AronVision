package com.uisrael.embutidos.infraestructura.presistencia.jpa;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "proveedor")
@Data
public class ProveedorJpa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idProveedor;

    @Column(nullable = false, unique = true, length = 13)
    private String ruc;

    @Column(nullable = false, length = 150)
    private String razonSocial;

    @Column(length = 30)
    private String telefono;

    @Column(length = 100)
    private String email;

    @Column(length = 200)
    private String direccion;

    // true = APROBADO, false = SUSPENDIDO (simple para el parcial)
    @Column(nullable = false)
    private boolean aprobado;

    // Relación opcional (si quieres navegar desde proveedor a sus OC)
    @OneToMany(mappedBy = "proveedor")
    private List<OrdenCompraJpa> ordenesCompra;
}
