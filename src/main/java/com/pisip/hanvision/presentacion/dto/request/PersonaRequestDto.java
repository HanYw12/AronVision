package com.pisip.hanvision.presentacion.dto.request;

import java.util.List;

import com.pisip.hanvision.presentacion.dto.response.HistoriaResponseDto;

import lombok.Data;

@Data
public class PersonaRequestDto {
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
