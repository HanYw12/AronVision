package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;

import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.RolMenuJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.RolMenuSpringDataJpaRepository;

public class RolMenuRepositorioAdaptador implements RolMenuRepositorio {

    private final RolMenuSpringDataJpaRepository repo;
    private final RolMenuJpaMapper mapper;

    public RolMenuRepositorioAdaptador(RolMenuSpringDataJpaRepository repo, RolMenuJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public RolMenu guardar(RolMenu rolMenu) {
        var saved = repo.save(mapper.toEntityJpa(rolMenu));
        return mapper.toDomain(saved);
    }

    @Override
    public List<RolMenu> buscarPorId(Long id) {
        return repo.findByRol_Id(id).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<RolMenu> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }

}
