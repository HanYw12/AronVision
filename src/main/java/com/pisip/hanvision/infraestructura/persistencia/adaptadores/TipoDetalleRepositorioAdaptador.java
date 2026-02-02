package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.TipoDetalleJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.TipoDetalleSpringDataJpaRepository;

public class TipoDetalleRepositorioAdaptador implements TipoDetalleRepositorio {

    private final TipoDetalleSpringDataJpaRepository repo;
    private final TipoDetalleJpaMapper mapper;

    public TipoDetalleRepositorioAdaptador(TipoDetalleSpringDataJpaRepository repo, TipoDetalleJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public TipoDetalle guardar(TipoDetalle tipoDetalle) {
        var saved = repo.save(mapper.toEntityJpa(tipoDetalle));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<TipoDetalle> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<TipoDetalle> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
}
