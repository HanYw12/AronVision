package com.pisip.hanvision.aplicacion.casouso.entrada;

public interface PasswordEncoderPort {
	String encode(String rawPassword);

	boolean validate(String rawPassword, String encodedPassword);
}