package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "hc_historia")
public class HistoriaJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Si ya tienes entidades Paciente y Profesional, cambia a @ManyToOne.
    @Column(name = "paciente_id", nullable = false)
    private UsuarioJpa pacienteId;

    @Column(name = "profesional_id", nullable = false)
    private UsuarioJpa profesionalId;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_historia_id", nullable = false, foreignKey = @ForeignKey(name = "fk_historia_tipo_historia"))
    private TipoHistoriaJpa tipoHistoria;

    @Column(name = "fecha_atencion", nullable = false)
    private LocalDateTime fechaAtencion = LocalDateTime.now();

    @Column(nullable = false, length = 30)
    private String estado = "BORRADOR";

    @Column(name = "observacion_general", length = 2000)
    private String observacionGeneral;

    @OneToMany(mappedBy = "historia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistoriaDetalleJpa> detalles = new ArrayList<>();

    // getters/setters
}