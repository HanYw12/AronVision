package com.pisip.hanvision.infreaestructura.configuracion;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;


import com.pisip.hanvision.aplicacion.casouso.entrada.PasswordEncoderPort;

@Component
public class BCryptPasswordEncoderAdapter implements PasswordEncoderPort {

	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	@Override
	public String encode(String rawPassword) {
		return encoder.encode(rawPassword);
	}
}
