package com.pisip.hanvision.presentacion.dto.request;

import lombok.Data;

@Data
public class RoleRequestDto {
    private Long id;
    private String nombre;
    private Boolean activo;
}