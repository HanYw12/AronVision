package com.pisip.hanvision.presentacion.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HistoriaResponseDto {
    private Long id;
    private PersonaResponseDto pacienteId;
    private UsuarioResponseDto profesionalId;
    private TipoHistoriaResponseDto tipoHistoriaId;
    private LocalDateTime fechaAtencion;
    private String estado;
    private String observacionGeneral;
    private List<HistoriaDetalleResponseDto> detalles;
}