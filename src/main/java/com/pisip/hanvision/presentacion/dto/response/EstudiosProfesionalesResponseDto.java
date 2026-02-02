package com.pisip.hanvision.presentacion.dto.response;

import java.time.LocalDate;

import lombok.Data;

@Data
public class EstudiosProfesionalesResponseDto {
    private Long id;
    private Long usuarioId;
    private String profesional;
    private String titulo;
    private String institucion;
    private String nivel;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Boolean enCurso;
    private String observaciones;
}