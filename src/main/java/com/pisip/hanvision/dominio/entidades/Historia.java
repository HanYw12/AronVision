package com.pisip.hanvision.dominio.entidades;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Historia {

    private Long id;

    private Usuario paciente;
    private Usuario profesional;

    private TipoHistoria tipoHistoria;

    private LocalDateTime fechaAtencion;
    private String estado;
    private String observacionGeneral;

    private List<HistoriaDetalle> detalles = new ArrayList<>();

    public Historia() {
    }

    // getters/setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getPaciente() {
        return paciente;
    }

    public void setPaciente(Usuario paciente) {
        this.paciente = paciente;
    }

    public Usuario getProfesional() {
        return profesional;
    }

    public void setProfesional(Usuario profesional) {
        this.profesional = profesional;
    }

    public TipoHistoria getTipoHistoria() {
        return tipoHistoria;
    }

    public void setTipoHistoria(TipoHistoria tipoHistoria) {
        this.tipoHistoria = tipoHistoria;
    }

    public LocalDateTime getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(LocalDateTime fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacionGeneral() {
        return observacionGeneral;
    }

    public void setObservacionGeneral(String observacionGeneral) {
        this.observacionGeneral = observacionGeneral;
    }

    public List<HistoriaDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<HistoriaDetalle> detalles) {
        this.detalles = detalles;
    }
}
