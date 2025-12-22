package com.pisip.hanvision.aplicacion.casouso.impl;

import com.pisip.hanvision.aplicacion.casouso.entrada.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.casouso.entrada.UsuarioRepositorio;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;

public class CrearUsuarioCasoUsoImpl implements CrearUsuarioCasoUso {

	private final UsuarioRepositorio usuarioRepositorio;
	private final PasswordEncoderPort passwordEncoder;

	public CrearUsuarioCasoUsoImpl(UsuarioRepositorio usuarioRepositorio, PasswordEncoderPort passwordEncoder) {
		this.usuarioRepositorio = usuarioRepositorio;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public Usuario ejecutar(Usuario usuario) {
		if (usuarioRepositorio.buscarPorUsername(usuario.getUsername()).isPresent()) {
			throw new ReglaNegocioException("Usuario ya existe");
		}

		usuario.setPasswordHash(passwordEncoder.encode(usuario.getPasswordHash()));

		usuario.setActivo(true);
		return usuarioRepositorio.guardar(usuario);
	}
}