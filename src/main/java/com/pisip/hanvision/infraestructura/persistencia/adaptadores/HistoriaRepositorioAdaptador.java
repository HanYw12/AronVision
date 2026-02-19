package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaSpringDataJpaRepository;

public class HistoriaRepositorioAdaptador implements HistoriaRepositorio {

    private final HistoriaSpringDataJpaRepository repo;
    private final HistoriaJpaMapper mapper;

    public HistoriaRepositorioAdaptador(HistoriaSpringDataJpaRepository repo, HistoriaJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public Historia guardar(Historia historia) {
        var saved = repo.save(mapper.toEntityJpa(historia));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Historia> buscarPorId(Long id) {
        return repo.findById(id)
                .map(mapper::toDomain);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Historia> listar() {
        return repo.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }
}
