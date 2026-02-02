package com.pisip.hanvision.infraestructura.seguridad;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;

@Component("BCryptPasswordEncoderAdapter")
public class BCryptPasswordEncoderAdapter implements PasswordEncoderPort {

	private final BCryptPasswordEncoder encoder;

	public BCryptPasswordEncoderAdapter() {
		this.encoder = new BCryptPasswordEncoder();
	}

	@Override
	public String encode(String rawPassword) {
		return encoder.encode(rawPassword);
	}

	@Override
	public boolean validate(String rawPassword, String encodedPassword) {
		return encoder.matches(rawPassword, encodedPassword);
	}
}