package com.pisip.hanvision.aplicacion.casouso.entrada.usuario;

public interface PasswordEncoderPort {
	String encode(String rawPassword);

	boolean validate(String rawPassword, String encodedPassword);
}