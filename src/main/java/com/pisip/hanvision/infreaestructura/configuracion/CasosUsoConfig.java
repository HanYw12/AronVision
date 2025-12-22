package com.pisip.hanvision.infreaestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.aplicacion.casouso.entrada.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.casouso.entrada.UsuarioRepositorio;
import com.pisip.hanvision.aplicacion.casouso.impl.CrearUsuarioCasoUsoImpl;

@Configuration
public class CasosUsoConfig {

	@Bean
	public CrearUsuarioCasoUso crearUsuarioCasoUso(UsuarioRepositorio usuarioRepositorio,
			PasswordEncoderPort passwordEncoder) {

		return new CrearUsuarioCasoUsoImpl(usuarioRepositorio, passwordEncoder);
	}
}