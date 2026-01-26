package com.uisrael.embutidos.presentacion.dto.reponse;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductoInsumoResponseDTO {

    private Long idProductoInsumo;
    private String codigo;
    private String nombre;
    private String unidadMedida;
    private BigDecimal costoReferencial;
    private boolean perecible;
    private boolean activo;
}
