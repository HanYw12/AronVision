package com.pisip.hanvision.presentacion.dto.response;

import lombok.Data;

@Data
public class RolMenuResponseDto {
    private Long id;
    private RoleResponseDto rolId;
    private MenuResponseDto menuId;
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canDelete;
    // Estado
    private boolean activo;
}
