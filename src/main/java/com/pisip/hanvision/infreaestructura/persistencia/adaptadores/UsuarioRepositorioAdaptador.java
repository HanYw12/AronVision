package com.pisip.hanvision.infreaestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.pisip.hanvision.aplicacion.casouso.entrada.UsuarioRepositorio;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infreaestructura.persistencia.mapeadores.UsuarioJpaMapper;
import com.pisip.hanvision.infreaestructura.repositorios.UsuarioSpringDataJpaRepository;

@Repository
public class UsuarioRepositorioAdaptador implements UsuarioRepositorio {

    private final UsuarioSpringDataJpaRepository repo;
    private final UsuarioJpaMapper mapper = new UsuarioJpaMapper();

    public UsuarioRepositorioAdaptador(UsuarioSpringDataJpaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        var saved = repo.save(mapper.aJpa(usuario));
        return mapper.aDominio(saved);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::aDominio);
    }

    @Override
    public Optional<Usuario> buscarPorUsername(String username) {
        return repo.findByUsername(username).map(mapper::aDominio);
    }

    @Override
    public List<Usuario> listar() {
        return repo.findAll().stream().map(mapper::aDominio).toList();
    }
}