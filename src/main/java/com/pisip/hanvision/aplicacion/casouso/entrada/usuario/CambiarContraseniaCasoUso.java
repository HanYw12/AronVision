package com.pisip.hanvision.aplicacion.casouso.entrada.usuario;

import com.pisip.hanvision.dominio.entidades.CambioContrasenia;
import com.pisip.hanvision.dominio.entidades.Usuario;

public interface CambiarContraseniaCasoUso {
	Usuario ejecutar(CambioContrasenia usuario);
}