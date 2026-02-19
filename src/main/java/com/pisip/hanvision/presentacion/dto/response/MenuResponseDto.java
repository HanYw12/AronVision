package com.pisip.hanvision.presentacion.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MenuResponseDto {
    private Long id;
    private MenuResponseDto parentId;
    private String codigo;
    private String titulo;
    private String ruta;
    private String icono;
    private int orden = 0;
    private boolean visible = true;
    private boolean activo = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}