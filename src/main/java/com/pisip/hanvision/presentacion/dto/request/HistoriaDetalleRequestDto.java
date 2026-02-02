package com.pisip.hanvision.presentacion.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class HistoriaDetalleRequestDto {
    private Long historiaId;
    private Long tipoDetalleId;
    private String valorTexto;
    private BigDecimal valorNumero;
    private LocalDate valorFecha;
    private Boolean valorBool;
    private String valorJson;
}