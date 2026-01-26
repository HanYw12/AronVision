package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.pisip.hanvision.aplicacion.casouso.entrada.UsuarioRepositorio;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UsuarioJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.UsuarioSpringDataJpaRepository;

public class UsuarioRepositorioAdaptador implements UsuarioRepositorio {

    private final UsuarioSpringDataJpaRepository repo;
    private final UsuarioJpaMapper mapper;

    public UsuarioRepositorioAdaptador(UsuarioSpringDataJpaRepository repo, UsuarioJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        var saved = repo.save(mapper.toEntityJpa(usuario));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorUsername(String username) {
        return repo.findByUsername(username).map(mapper::toDomain);
    }

    @Override
    public List<Usuario> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
}
