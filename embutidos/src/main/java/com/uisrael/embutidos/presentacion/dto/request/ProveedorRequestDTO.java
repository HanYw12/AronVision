package com.uisrael.embutidos.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class ProveedorRequestDTO {

    @NotNull
    private Long idProveedor;

    @NotBlank
    @Size(min = 10, max = 13)
    private String ruc;

    @NotBlank
    private String razonSocial;

    @NotBlank
    private String telefono;

    @NotBlank
    private String email;

    @NotBlank
    private String direccion;

    @NotNull
    private Boolean aprobado;
}
