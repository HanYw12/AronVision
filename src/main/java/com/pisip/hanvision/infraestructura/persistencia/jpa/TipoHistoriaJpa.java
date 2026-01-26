package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "hc_tipo_historia", uniqueConstraints = @UniqueConstraint(name = "uk_hc_tipo_historia_codigo", columnNames = "codigo"))
public class TipoHistoriaJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String codigo;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "tipoHistoria", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("orden ASC")
    private List<TipoDetalleJpa> detalles = new ArrayList<>();

    @OneToMany(mappedBy = "tipoHistoria")
    private List<HistoriaJpa> historias = new ArrayList<>();

    // getters/setters
    // equals/hashCode recomendado por id
}
