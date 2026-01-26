package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.aplicacion.casouso.entrada.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.LoginCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.casouso.entrada.UsuarioRepositorio;
import com.pisip.hanvision.aplicacion.casouso.impl.CrearUsuarioCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.LoginCasoUsoImpl;

@Configuration
public class CasosUsoConfig {

	@Bean
	public CrearUsuarioCasoUso crearUsuarioCasoUso(UsuarioRepositorio usuarioRepositorio,
			PasswordEncoderPort passwordEncoder) {
		return new CrearUsuarioCasoUsoImpl(usuarioRepositorio, passwordEncoder);
	}

	@Bean
	public LoginCasoUso loginCasoUso(UsuarioRepositorio usuarioRepositorio, PasswordEncoderPort passwordEncoder) {
		return new LoginCasoUsoImpl(usuarioRepositorio, passwordEncoder);
	}
}