package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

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