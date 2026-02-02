package com.pisip.hanvision.presentacion.dto.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class EstudiosProfesionalesRequestDto {
    private String profesional;
    private String titulo;
    private String institucion;
    private String nivel;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Boolean enCurso;
    private String observaciones;
    private Long usuario;
}