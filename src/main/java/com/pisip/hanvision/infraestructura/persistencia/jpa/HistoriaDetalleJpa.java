package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historia_detalle")
public class HistoriaDetalleJpa {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id_historia_detalle")
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "historia_id", nullable = false)
        private HistoriaJpa historia;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "tipo_detalle_id", nullable = false)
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

        @Column(name = "valor_json")
        private String valorJson;

        @Column(name = "created_at")
        private LocalDateTime createdAt = LocalDateTime.now();

        // getters/setters

        @PrePersist
        public void prePersist() {
                if (createdAt == null)
                        createdAt = LocalDateTime.now();
        }
}