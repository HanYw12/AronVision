package com.pisip.hanvision.presentacion.dto.response;

import java.util.List;

import lombok.Data;

@Data
public class UserRoleResponseDto {
    private Long id;
    private Long usuarioId;
    private List<Long> roleId;
    private Boolean activo;
}