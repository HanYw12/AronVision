package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.HistoriaDetalleJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.HistoriaDetalleSpringDataJpaRepository;

public class HistoriaDetalleRepositorioAdaptador implements HistoriaDetalleRepositorio {

    private final HistoriaDetalleSpringDataJpaRepository repo;
    private final HistoriaDetalleJpaMapper mapper;

    public HistoriaDetalleRepositorioAdaptador(
            HistoriaDetalleSpringDataJpaRepository repo,
            HistoriaDetalleJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public HistoriaDetalle guardar(HistoriaDetalle detalle) {
        var saved = repo.save(mapper.toEntityJpa(detalle));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<HistoriaDetalle> buscarPorId(Long id) {
        return repo.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<HistoriaDetalle> listar() {
        return repo.findAll().stream().map(mapper::toDomain).toList();
    }
}
