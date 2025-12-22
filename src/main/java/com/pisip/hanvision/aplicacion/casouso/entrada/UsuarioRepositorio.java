package com.pisip.hanvision.aplicacion.casouso.entrada;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Usuario;

public interface UsuarioRepositorio {
	Usuario guardar(Usuario usuario);

	Optional<Usuario> buscarPorId(Long id);

	Optional<Usuario> buscarPorUsername(String username);

	List<Usuario> listar();
}