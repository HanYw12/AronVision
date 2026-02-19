package com.pisip.hanvision.dominio.gateway;

import com.pisip.hanvision.aplicacion.excepciones.EmailException;
import com.pisip.hanvision.dominio.entidades.Email;

public interface EmailGateway {
    void enviar(Email email) throws EmailException;

}