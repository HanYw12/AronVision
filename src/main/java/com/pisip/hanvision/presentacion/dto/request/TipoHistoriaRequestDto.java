package com.pisip.hanvision.presentacion.dto.request;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class TipoHistoriaRequestDto {
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String usuario;
    private boolean activo;
    private List<TipoDetalleRequestDto> detalles = new ArrayList<>();
    private List<HistoriaRequestDto> historias = new ArrayList<>();

}