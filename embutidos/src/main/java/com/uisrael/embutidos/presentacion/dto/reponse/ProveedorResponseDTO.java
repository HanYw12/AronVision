package com.uisrael.embutidos.presentacion.dto.reponse;

import lombok.Data;

@Data
public class ProveedorResponseDTO {

    private String ruc;
    private String razonSocial;
    private String telefono;
    private String email;
    private String direccion;
    private boolean aprobado;
}