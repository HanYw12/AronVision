package com.pisip.hanvision.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class HistoriaDetalle {

    private Long id;

    private Historia historia;

    private TipoDetalle tipoDetalle;

    // Estrategia multi-columna (igual que JPA)
    private String valorTexto;

    private BigDecimal valorNumero;

    private LocalDate valorFecha;

    private Boolean valorBool;

    private String valorJson;

    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Historia getHistoria() {
        return historia;
    }

    public void setHistoria(Historia historia) {
        this.historia = historia;
    }

    public TipoDetalle getTipoDetalle() {
        return tipoDetalle;
    }

    public void setTipoDetalle(TipoDetalle tipoDetalle) {
        this.tipoDetalle = tipoDetalle;
    }

    public String getValorTexto() {
        return valorTexto;
    }

    public void setValorTexto(String valorTexto) {
        this.valorTexto = valorTexto;
    }

    public BigDecimal getValorNumero() {
        return valorNumero;
    }

    public void setValorNumero(BigDecimal valorNumero) {
        this.valorNumero = valorNumero;
    }

    public LocalDate getValorFecha() {
        return valorFecha;
    }

    public void setValorFecha(LocalDate valorFecha) {
        this.valorFecha = valorFecha;
    }

    public Boolean getValorBool() {
        return valorBool;
    }

    public void setValorBool(Boolean valorBool) {
        this.valorBool = valorBool;
    }

    public String getValorJson() {
        return valorJson;
    }

    public void setValorJson(String valorJson) {
        this.valorJson = valorJson;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public HistoriaDetalle(Long id, Historia historia, TipoDetalle tipoDetalle, String valorTexto,
            BigDecimal valorNumero, LocalDate valorFecha, Boolean valorBool, String valorJson,
            LocalDateTime createdAt) {
        this.id = id;
        this.historia = historia;
        this.tipoDetalle = tipoDetalle;
        this.valorTexto = valorTexto;
        this.valorNumero = valorNumero;
        this.valorFecha = valorFecha;
        this.valorBool = valorBool;
        this.valorJson = valorJson;
        this.createdAt = createdAt;
    }

    public HistoriaDetalle() {
    }

}