package com.pisip.hanvision.presentacion.dto.response;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class TipoDetalleResponseDto {
    private Long id;
    private Long tipoHistoria;
    private String codigo;
    private String label;
    private String tipoDato;
    private boolean requerido = false;
    private Integer orden = 0;
    private String opcionesJson;
    private boolean activo;
    private List<HistoriaDetalleResponseDto> historiaDetalles = new ArrayList<>();
}