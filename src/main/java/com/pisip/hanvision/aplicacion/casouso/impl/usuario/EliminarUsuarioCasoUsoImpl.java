package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.EliminarUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

public class EliminarUsuarioCasoUsoImpl implements EliminarUsuarioCasoUso {

    private final UsuarioRepositorio repo;

    public EliminarUsuarioCasoUsoImpl(UsuarioRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public void ejecutar(Long id) {
        repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado con id: " + id));
        // repo.eliminarPorId(id); cambiar
    }
}