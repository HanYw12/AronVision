package com.pisip.hanvision.aplicacion.casouso.entrada.usuario;

import com.pisip.hanvision.aplicacion.casouso.salida.LoginResult;

public interface LoginCasoUso {
	LoginResult ejecutar(String email, String password);
}