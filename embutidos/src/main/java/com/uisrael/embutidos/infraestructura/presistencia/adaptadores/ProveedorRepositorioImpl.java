package com.uisrael.embutidos.infraestructura.presistencia.adaptadores;

import java.util.List;
import java.util.Optional;


import com.uisrael.embutidos.dominio.entidades.Proveedor;
import com.uisrael.embutidos.dominio.repositorios.IProveedorRepositorio;
import com.uisrael.embutidos.infraestructura.presistencia.jpa.ProveedorJpa;
import com.uisrael.embutidos.infraestructura.presistencia.mapeadores.IProveedorJpaMapper;
import com.uisrael.embutidos.infraestructura.respositorios.ProveedorJpaRepositorio;

public class ProveedorRepositorioImpl implements IProveedorRepositorio {

    private final ProveedorJpaRepositorio jpaRepository;
    private final IProveedorJpaMapper entityMapper;

    public ProveedorRepositorioImpl(ProveedorJpaRepositorio jpaRepository,
            IProveedorJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        ProveedorJpa entity = entityMapper.toEntity(proveedor);
        ProveedorJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<Proveedor> buscarPorId(long idProveedor) {
        return jpaRepository.findById(idProveedor)
                .map(entityMapper::toDomain);
    }

    @Override
    public List<Proveedor> listarTodos() {
        return jpaRepository.findAll()
                .stream()
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public void eliminar(long idProveedor) {
        jpaRepository.deleteById(idProveedor);
    }
}
