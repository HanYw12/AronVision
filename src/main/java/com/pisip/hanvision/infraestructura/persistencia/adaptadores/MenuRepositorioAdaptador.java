package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.MenuJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.MenuSpringDataJpaRepository;

public class MenuRepositorioAdaptador implements MenuRepositorio {

    private final MenuSpringDataJpaRepository repo;
    private final MenuJpaMapper mapper;

    public MenuRepositorioAdaptador(MenuSpringDataJpaRepository repo, MenuJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public Menu guardar(Menu menu) {
        var saved = repo.save(mapper.toEntityJpa(menu));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Menu> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Menu> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }

}
