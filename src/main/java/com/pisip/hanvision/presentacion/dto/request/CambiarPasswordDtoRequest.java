package com.pisip.hanvision.presentacion.dto.request;

import lombok.Data;

@Data
public class CambiarPasswordDtoRequest {
    private Long idUsuario;
    private String passwordTemp;
    private String password;
}
