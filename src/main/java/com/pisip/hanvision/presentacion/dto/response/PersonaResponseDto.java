package com.pisip.hanvision.presentacion.dto.response;

import java.util.List;

import lombok.Data;

@Data
public class PersonaResponseDto {
    private Long id;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private String direccion;
    private boolean estado;
    private List<HistoriaResponseDto> historias;
}
