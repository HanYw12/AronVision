package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

public class CrearUsuarioCasoUsoImpl implements CrearUsuarioCasoUso {

	private final UsuarioRepositorio usuarioRepositorio;
	private final PasswordEncoderPort passwordEncoder;
	private final EnviarEmailUseCase enviarEmailCasoUso;

	public CrearUsuarioCasoUsoImpl(UsuarioRepositorio usuarioRepositorio, PasswordEncoderPort passwordEncoder,
			EnviarEmailUseCase enviarEmailCasoUso) {
		this.usuarioRepositorio = usuarioRepositorio;
		this.passwordEncoder = passwordEncoder;
		this.enviarEmailCasoUso = enviarEmailCasoUso;
	}

	@Override
	public Usuario ejecutar(Usuario usuario) {
		try {
			Usuario usuarioGuardado = new Usuario();
			String password = usuario.getPasswordHash();
			if (usuario.getIdUsuario() == null) {
				if (usuarioRepositorio.buscarPorUsername(usuario.getUsername()).isPresent()) {
					throw new ReglaNegocioException("Usuario ya existe");
				}
				usuario.setPasswordHash(passwordEncoder.encode(usuario.getPasswordHash()));
				usuario.setFirstLogin(true);
				usuarioGuardado = usuarioRepositorio.guardar(usuario);
				enviarEmailCasoUso.enviarEmailBienvenida(
						usuarioGuardado.getEmail(),
						usuarioGuardado.getUsername(), password);
			} else {
				usuarioGuardado = usuarioRepositorio.buscarPorId(usuario.getIdUsuario()).orElseThrow(
						() -> new ReglaNegocioException("No existe el usuario"));
				// EMAIL
				if (usuario.getEmail() != null && !usuario.getEmail().isBlank()) {
					usuarioGuardado.setEmail(usuario.getEmail());
				}

				// PASSWORD
				if (usuario.getPasswordHash() != null && !usuario.getPasswordHash().isBlank()) {
					usuarioGuardado.setPasswordHash(passwordEncoder.encode(usuario.getPasswordHash()));
					usuarioGuardado.setFirstLogin(true);
				}

				// ACTIVO
				usuarioGuardado.setActivo(usuario.getActivo());

				// ROLES
				usuarioGuardado.setRol(usuario.getRol());

				// ESTUDIOS
				// if (usuario.getEstudiosProfesional() != null) {
				// usuarioGuardado.setEstudiosProfesional(usuario.getEstudiosProfesional());
				// }

				// PERSONA
				// if (usuario.getPersona() != null) {
				// usuarioGuardado.setPersona(usuario.getPersona());
				// }

				usuarioGuardado = usuarioRepositorio.guardar(usuarioGuardado);
				if (usuario.getPasswordHash() != null && !usuario.getPasswordHash().isBlank() && usuario.getActivo()) {
					enviarEmailCasoUso.enviarEmailBienvenida(
							usuarioGuardado.getEmail(),
							usuarioGuardado.getUsername(), password);
				}

			}

			return usuarioGuardado;
		} catch (Exception e) {
			// LOG ERROR - PERO NO INTERRUMPE EL FLUJO PRINCIPAL
			System.err.println("Error enviando email de bienvenida: " + e.getMessage());
			throw new ReglaNegocioException("Error al crear el usuario");
		}

	}
}