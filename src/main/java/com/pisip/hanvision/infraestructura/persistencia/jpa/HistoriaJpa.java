package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historia")
public class HistoriaJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "paciente_id", nullable = false, foreignKey = @ForeignKey(name = "fk_historia_paciente"))
    private PersonaJpa paciente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "profesional_id", nullable = false, foreignKey = @ForeignKey(name = "fk_historia_profesional"))
    private UsuarioJpa profesional;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tipo_historia_id", nullable = false, foreignKey = @ForeignKey(name = "fk_historia_tipo_historia"))
    private TipoHistoriaJpa tipoHistoria;

    @Column(name = "fecha_atencion", nullable = false)
    private LocalDateTime fechaAtencion;

    @Column(nullable = false, length = 30)
    private String estado = "BORRADOR";

    @Column(name = "observacion_general", length = 2000)
    private String observacionGeneral;

    @OneToMany(mappedBy = "historia", cascade = CascadeType.MERGE, orphanRemoval = true)
    private List<HistoriaDetalleJpa> detalles = new ArrayList<>();
}