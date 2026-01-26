package com.uisrael.embutidos.presentacion.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import lombok.Data;

@Data
public class ProductoInsumoRequestDTO {

    @NotNull
    private Long idProductoInsumo;

    @NotBlank
    private String codigo;

    @NotBlank
    private String nombre;

    @NotBlank
    private String unidadMedida;

    @NotNull
    @PositiveOrZero
    private BigDecimal costoReferencial;

    @NotNull
    private Boolean perecible;

    @NotNull
    private Boolean activo;
}
