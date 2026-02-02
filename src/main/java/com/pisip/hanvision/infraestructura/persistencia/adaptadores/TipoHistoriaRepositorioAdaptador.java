package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.TipoHistoriaJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.TipoHistoriaSpringDataJpaRepository;

public class TipoHistoriaRepositorioAdaptador implements TipoHistoriaRepositorio {

    private final TipoHistoriaSpringDataJpaRepository repo;
    private final TipoHistoriaJpaMapper mapper;

    public TipoHistoriaRepositorioAdaptador(TipoHistoriaSpringDataJpaRepository repo, TipoHistoriaJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public TipoHistoria guardar(TipoHistoria tipoHistoria) {
        var saved = repo.save(mapper.toEntityJpa(tipoHistoria));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<TipoHistoria> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomainWithRelaciones);
    }

    @Override
    public List<TipoHistoria> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
}
