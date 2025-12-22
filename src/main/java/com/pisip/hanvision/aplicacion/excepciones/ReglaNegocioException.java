package com.pisip.hanvision.aplicacion.excepciones;

public class ReglaNegocioException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ReglaNegocioException(String message) {
        super(message);
    }
}

