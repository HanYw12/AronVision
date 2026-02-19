package com.pisip.hanvision.presentacion.dto.request;

import java.time.LocalDateTime;
import java.util.List;

import com.pisip.hanvision.presentacion.dto.response.HistoriaDetalleResponseDto;

import lombok.Data;

@Data
public class HistoriaRequestDto {
    private Long id;
    private Long pacienteId;
    private Long profesionalId;
    private Long tipoHistoriaId;
    private LocalDateTime fechaAtencion;
    private String estado;
    private String observacionGeneral;
    private List<HistoriaDetalleResponseDto> detalles;
}