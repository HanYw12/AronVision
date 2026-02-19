package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CambiarContraseniaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.CambioContrasenia;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

public class CambiarContraseniaCasoUsoImpl implements CambiarContraseniaCasoUso {
	private final UsuarioRepositorio repo;
	private final PasswordEncoderPort passwordEncoder;

	public CambiarContraseniaCasoUsoImpl(UsuarioRepositorio repo, PasswordEncoderPort passwordEncoder) {
		this.repo = repo;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public Usuario ejecutar(CambioContrasenia id) {
		Usuario usuario = repo.buscarPorId(id.getIdUsuario())
				.orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado con id: " + id));
		if (!passwordEncoder.validate(id.getPasswordTemp(), usuario.getPasswordHash())) {
			return null;
			// return new LoginResult(false, null, "Credenciales inválidas");
		}
		usuario.setFirstLogin(false);
		usuario.setPasswordHash(passwordEncoder.encode(id.getPassword()));

		return repo.guardar(usuario);
	}
}