package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "menu")
@Data
public class MenuJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Menú jerárquico (padre/hijo)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private MenuJpa parent;

    @OneToMany(mappedBy = "parent", fetch = FetchType.LAZY)
    private List<MenuJpa> children = new ArrayList<>();

    @Column(name = "codigo", nullable = false, length = 80, unique = true)
    private String codigo;

    @Column(name = "titulo", nullable = false, length = 120)
    private String titulo;

    @Column(name = "ruta", length = 255)
    private String ruta;

    @Column(name = "icono", length = 80)
    private String icono;

    @Column(name = "orden", nullable = false)
    private Integer orden = 0;

    @Column(name = "visible", nullable = false)
    private Boolean visible = true;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    // Relación inversa hacia la tabla puente (no es obligatorio, pero suele ser
    // útil)
    @OneToMany(mappedBy = "menu", fetch = FetchType.LAZY)
    private List<RolMenuJpa> roles = new ArrayList<>();
}