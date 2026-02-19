package com.pisip.hanvision.aplicacion.casouso.entrada.usuario;

import com.pisip.hanvision.dominio.entidades.Usuario;

public interface LoginCasoUso {
	Usuario ejecutar(String email, String password);
}