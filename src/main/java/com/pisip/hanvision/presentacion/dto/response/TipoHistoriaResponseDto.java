package com.pisip.hanvision.presentacion.dto.response;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class TipoHistoriaResponseDto {
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private boolean activo;
    private String usuario;
    private List<TipoDetalleResponseDto> detalles = new ArrayList<>();
    private List<HistoriaResponseDto> historias = new ArrayList<>();

}