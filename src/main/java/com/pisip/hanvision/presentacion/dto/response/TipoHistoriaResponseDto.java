package com.pisip.hanvision.presentacion.dto.response;

import java.util.ArrayList;
import java.util.List;

import com.pisip.hanvision.dominio.entidades.Historia;

import lombok.Data;

@Data
public class TipoHistoriaResponseDto {
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private boolean activo;
    private List<TipoDetalleResponseDto> detalles = new ArrayList<>();
    private List<Historia> historias = new ArrayList<>();

}