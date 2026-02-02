package com.pisip.hanvision.dominio.entidades;

public class UserRole {

    private Long id;
    private Usuario usuario;
    private Role role;
    private Boolean activo;

    public UserRole() {
    }

    public UserRole(Long id, Usuario usuario, Role role, Boolean activo) {
        this.id = id;
        this.usuario = usuario;
        this.role = role;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Role getRole() {
        return role;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}