package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.BuscarUsuarioPorIdCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

public class BuscarUsuarioPorIdCasoUsoImpl implements BuscarUsuarioPorIdCasoUso {

    private final UsuarioRepositorio repo;

    public BuscarUsuarioPorIdCasoUsoImpl(UsuarioRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public Usuario ejecutar(Long id) {
        return repo.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado con id: " + id));
    }
}