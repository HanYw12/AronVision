package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.LoginCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.casouso.salida.LoginResult;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;

public class LoginCasoUsoImpl implements LoginCasoUso {

	private final UsuarioRepositorio usuarioRepositorio;
	private final PasswordEncoderPort passwordEncoder;

	public LoginCasoUsoImpl(UsuarioRepositorio usuarioRepositorio, PasswordEncoderPort passwordEncoder) {
		this.usuarioRepositorio = usuarioRepositorio;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public Usuario ejecutar(String username, String password) {

		Usuario usuario = usuarioRepositorio.buscarPorUsername(username)
				.orElseThrow(() -> new ReglaNegocioException("Credenciales inválidas"));
		if (usuario.getActivo() != true) {
			return null;
		}
		if (!passwordEncoder.validate(password, usuario.getPasswordHash())) {
			return null;
			// return new LoginResult(false, null, "Credenciales inválidas");
		}
		return usuario;
		// return new LoginResult(true, "cambiar xD", "Login exitoso");
	}
}
