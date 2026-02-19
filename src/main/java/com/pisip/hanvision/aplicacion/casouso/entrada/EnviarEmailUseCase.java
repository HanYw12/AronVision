package com.pisip.hanvision.aplicacion.casouso.entrada;

import com.pisip.hanvision.aplicacion.excepciones.EmailException;
import com.pisip.hanvision.dominio.entidades.Email;

public interface EnviarEmailUseCase {
    void enviarEmailSimple(Email email) throws EmailException;

    void enviarEmailBienvenida(String destinatario, String nombreUsuario, String passwordTemp) throws EmailException;
}