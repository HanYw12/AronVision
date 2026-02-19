package com.pisip.hanvision.presentacion.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class HistoriaDetalleResponseDto {
    private Long id;
    private Long historiaId;
    private TipoDetalleResponseDto tipoDetalleId;
    private String valorTexto;
    private BigDecimal valorNumero;
    private LocalDate valorFecha;
    private Boolean valorBool;
    private String valorJson;
    private LocalDateTime createdAt;
}