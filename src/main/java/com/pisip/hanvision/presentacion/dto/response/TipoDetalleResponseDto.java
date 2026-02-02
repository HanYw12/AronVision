package com.pisip.hanvision.presentacion.dto.response;

import java.util.ArrayList;
import java.util.List;

import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;

import lombok.Data;

@Data
public class TipoDetalleResponseDto {
    private Long id;

    // Relación (DOMINIO, no JPA)
    private Long tipoHistoria;

    private String codigo;
    private String label;
    private String tipoDato;

    private boolean requerido = false;
    private Integer orden = 0;

    // // JSON como String (para SELECT/MULTISELECT)
    private String opcionesJson;

    private boolean activo;

    // Relación inversa (DOMINIO, no JPA)
    private List<HistoriaDetalle> historiaDetalles = new ArrayList<>();
}