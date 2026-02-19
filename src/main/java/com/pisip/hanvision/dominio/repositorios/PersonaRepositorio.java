package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Persona;

public interface PersonaRepositorio {
	Persona guardar(Persona usuario);

	Optional<Persona> buscarPorId(Long id);

	List<Persona> buscarPorNombre(String nombre);

	List<Persona> buscarPorCedula(String nombre);

	List<Persona> listar();
}