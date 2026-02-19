package com.pisip.hanvision.presentacion.dto.request;

import java.util.List;

import lombok.Data;

@Data
public class UserRoleRequestDto {
    private Long usuarioId;
    private List<Long> roleId;
    private Boolean activo;
}