package com.pisip.hanvision.presentacion.dto.request;

import lombok.Data;

@Data
public class RolMenuRequestDto {
    private Long rolId;
    private Long menuId;
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canDelete;
    // Estado
    private boolean activo;
}
