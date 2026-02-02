package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.ActualizarUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

public class ActualizarUsuarioCasoUsoImpl implements ActualizarUsuarioCasoUso {

    private final UsuarioRepositorio repo;

    public ActualizarUsuarioCasoUsoImpl(UsuarioRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Usuario ejecutar(Long id, Usuario cambios) {
        Usuario existente = repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado con id: " + id));

        // merge básico (ajusta campos reales de tu dominio)
        existente.setUsername(cambios.getUsername());
        // existente.setEmail(cambios.getEmail());
        // existente.setActivo(cambios.getActivo()); cambiar
        if (cambios.getPasswordHash() != null && !cambios.getPasswordHash().isBlank()) {
            existente.setPasswordHash(cambios.getPasswordHash());
        }

        return repo.guardar(existente);
    }
}