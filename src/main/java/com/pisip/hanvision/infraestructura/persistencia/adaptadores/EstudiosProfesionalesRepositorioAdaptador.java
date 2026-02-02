package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.EstudiosProfesionalesJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.EstudiosProfesionalesSpringDataJpaRepository;

public class EstudiosProfesionalesRepositorioAdaptador
        implements EstudiosProfesionalesRepositorio {

    private final EstudiosProfesionalesSpringDataJpaRepository repo;
    private final EstudiosProfesionalesJpaMapper mapper;

    public EstudiosProfesionalesRepositorioAdaptador(
            EstudiosProfesionalesSpringDataJpaRepository repo,
            EstudiosProfesionalesJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public EstudiosProfesionales guardar(EstudiosProfesionales estudios) {
        var saved = repo.save(mapper.toEntityJpa(estudios));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<EstudiosProfesionales> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<EstudiosProfesionales> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
}
