package com.pisip.hanvision.presentacion.dto.request;

import lombok.Data;

@Data
public class UserRoleRequestDto {
    private Long usuarioId;
    private Long roleId;
    private Boolean activo;
}