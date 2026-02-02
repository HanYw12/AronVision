package com.pisip.hanvision.presentacion.dto.request;

import java.util.ArrayList;
import java.util.List;

import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;

import lombok.Data;

@Data
public class TipoDetalleRequestDto {
    private Long tipoHistoria;
    private String codigo;
    private String label;
    private String tipoDato;
    private boolean requerido = false;
    private Integer orden = 0;

    private String opcionesJson;

    private boolean activo;

    // Relación inversa (DOMINIO, no JPA)
    private List<HistoriaDetalle> historiaDetalles = new ArrayList<>();

}