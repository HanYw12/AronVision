package com.pisip.hanvision.presentacion.dto.request;

import lombok.Data;

@Data
public class EmailRequestDto {

    private String destinatario;

    private String asunto;

    private String cuerpo;
}