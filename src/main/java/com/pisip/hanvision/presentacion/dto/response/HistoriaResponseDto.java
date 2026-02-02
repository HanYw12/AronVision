package com.pisip.hanvision.presentacion.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class HistoriaResponseDto {
    private Long id;
    private Long pacienteId;
    private Long profesionalId;
    private Long tipoHistoriaId;
    private LocalDateTime fechaAtencion;
    private String estado;
    private String observacionGeneral;
    private List<HistoriaDetalleResponseDto> detalles;
}