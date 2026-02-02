package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import java.util.List;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.ListarUsuariosCasoUso;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;

public class ListarUsuariosCasoUsoImpl implements ListarUsuariosCasoUso {

    private final UsuarioRepositorio repo;

    public ListarUsuariosCasoUsoImpl(UsuarioRepositorio repo) {
        this.repo = repo;
    }

    @Override
    public List<Usuario> ejecutar() {
        return repo.listar();
    }
}
