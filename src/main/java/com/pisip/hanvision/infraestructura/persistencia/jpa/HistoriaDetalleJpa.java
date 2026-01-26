package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "hc_historia_detalle", uniqueConstraints = @UniqueConstraint(name = "uk_historia_tipo_detalle", columnNames = {
        "historia_id", "tipo_detalle_id" }), indexes = {
                @Index(name = "ix_historia_det_historia", columnList = "historia_id"),
                @Index(name = "ix_historia_det_tipo_detalle", columnList = "tipo_detalle_id")
        })
public class HistoriaDetalleJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "historia_id", nullable = false, foreignKey = @ForeignKey(name = "fk_historia_detalle_historia"))
    private HistoriaJpa historia;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_detalle_id", nullable = false, foreignKey = @ForeignKey(name = "fk_historia_detalle_tipo_detalle"))
    private TipoDetalleJpa tipoDetalle;

    // Estrategia "multi-columna" para valores:
    @Column(name = "valor_texto", length = 4000)
    private String valorTexto;

    @Column(name = "valor_numero", precision = 18, scale = 4)
    private java.math.BigDecimal valorNumero;

    @Column(name = "valor_fecha")
    private LocalDate valorFecha;

    @Column(name = "valor_bool")
    private Boolean valorBool;

    @Lob
    @Column(name = "valor_json")
    private String valorJson;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // getters/setters
}