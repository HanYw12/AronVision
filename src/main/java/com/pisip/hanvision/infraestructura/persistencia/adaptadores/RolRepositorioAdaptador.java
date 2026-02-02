package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.RoleJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.RoleSpringDataJpaRepository;

public class RolRepositorioAdaptador implements RoleRepositorio {

    private final RoleSpringDataJpaRepository repo;
    private final RoleJpaMapper mapper;

    public RolRepositorioAdaptador(RoleSpringDataJpaRepository repo, RoleJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public Optional<Role> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Role> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Role guardar(Role role) {
        var saved = repo.save(mapper.toEntityJpa(role));
        return mapper.toDomain(saved);
    }

    @Override
    public void eliminarPorId(Long id) {
        repo.deleteById(id);
    }

    @Override
    public boolean existePorId(Long id) {
        return repo.existsById(id);
    }
}