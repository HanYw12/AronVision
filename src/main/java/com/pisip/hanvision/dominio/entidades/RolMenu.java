package com.pisip.hanvision.dominio.entidades;

public class RolMenu {

    private Long id;
    private Role rolId;
    private Menu menuId;

    private boolean canView = true;
    private boolean canCreate = false;
    private boolean canEdit = false;
    private boolean canDelete = false;

    // Estado
    private boolean activo = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Role getRolId() {
        return rolId;
    }

    public void setRolId(Role rolId) {
        this.rolId = rolId;
    }

    public Menu getMenuId() {
        return menuId;
    }

    public void setMenuId(Menu menuId) {
        this.menuId = menuId;
    }

    public boolean isCanView() {
        return canView;
    }

    public void setCanView(boolean canView) {
        this.canView = canView;
    }

    public boolean isCanCreate() {
        return canCreate;
    }

    public void setCanCreate(boolean canCreate) {
        this.canCreate = canCreate;
    }

    public boolean isCanEdit() {
        return canEdit;
    }

    public void setCanEdit(boolean canEdit) {
        this.canEdit = canEdit;
    }

    public boolean isCanDelete() {
        return canDelete;
    }

    public void setCanDelete(boolean canDelete) {
        this.canDelete = canDelete;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public RolMenu() {
    }

    public RolMenu(Long id, Role rolId, Menu menuId, boolean canView, boolean canCreate, boolean canEdit,
            boolean canDelete, boolean activo) {
        this.id = id;
        this.rolId = rolId;
        this.menuId = menuId;
        this.canView = canView;
        this.canCreate = canCreate;
        this.canEdit = canEdit;
        this.canDelete = canDelete;
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "RolMenu [id=" + id + ", rolId=" + rolId + ", menuId=" + menuId + ", canView=" + canView + ", canCreate="
                + canCreate + ", canEdit=" + canEdit + ", canDelete=" + canDelete + ", activo=" + activo + "]";
    }

}
