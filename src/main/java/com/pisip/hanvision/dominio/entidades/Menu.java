package com.pisip.hanvision.dominio.entidades;

import java.time.LocalDateTime;

public class Menu {
    private Long id;
    private Menu parentId;
    private String codigo;
    private String titulo;
    private String ruta;
    private String icono;
    private int orden = 0;
    private boolean visible = true;
    private boolean activo = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Menu() {
    }

    public Menu(Long id, Menu parentId, String codigo, String titulo, String ruta, String icono, int orden,
            boolean visible, boolean activo, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.parentId = parentId;
        this.codigo = codigo;
        this.titulo = titulo;
        this.ruta = ruta;
        this.icono = icono;
        this.orden = orden;
        this.visible = visible;
        this.activo = activo;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Menu getParentId() {
        return parentId;
    }

    public void setParentId(Menu parentId) {
        this.parentId = parentId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(String icono) {
        this.icono = icono;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Menu [id=" + id + ", parentId=" + parentId + ", codigo=" + codigo + ", titulo=" + titulo + ", ruta="
                + ruta + ", icono=" + icono + ", orden=" + orden + ", visible=" + visible + ", activo=" + activo
                + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
    }

}
