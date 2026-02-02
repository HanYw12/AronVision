package com.pisip.hanvision.infraestructura.persistencia.jpa;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tipo_detalle")
public class TipoDetalleJpa {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(optional = false, fetch = FetchType.LAZY)
        @JoinColumn(name = "tipo_historia_id", nullable = false, foreignKey = @ForeignKey(name = "fk_tipo_detalle_tipo_historia"))
        private TipoHistoriaJpa tipoHistoria;

        @Column(nullable = false, length = 50)
        private String codigo;

        @Column(nullable = false, length = 150)
        private String label;

        @Column(name = "tipo_dato", nullable = false, length = 20)
        private String tipoDato;

        @Column(nullable = false)
        private boolean requerido = false;

        @Column(nullable = false)
        private Integer orden = 0;

        @Column(name = "opciones_json")
        private String opcionesJson; // para SELECT/MULTISELECT

        @Column(nullable = false)
        private boolean activo;

        @OneToMany(mappedBy = "tipoDetalle")
        private List<HistoriaDetalleJpa> historiaDetalles = new ArrayList<>();

        // getters/setters
}