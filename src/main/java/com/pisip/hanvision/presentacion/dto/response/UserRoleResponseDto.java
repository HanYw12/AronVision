package com.pisip.hanvision.presentacion.dto.response;

import lombok.Data;

@Data
public class UserRoleResponseDto {
    private Long id;
    private Long usuarioId;
    private Long roleId;
    private Boolean activo;
}