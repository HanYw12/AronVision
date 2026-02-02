package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UserRoleJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.UserRoleSpringDataJpaRepository;

public class UserRoleRepositorioAdaptador implements UserRoleRepositorio {

    private final UserRoleSpringDataJpaRepository repo;
    private final UserRoleJpaMapper mapper;

    public UserRoleRepositorioAdaptador(UserRoleSpringDataJpaRepository repo, UserRoleJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public UserRole guardar(UserRole userRole) {
        var saved = repo.save(mapper.toEntityJpa(userRole));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<UserRole> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<UserRole> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
}
