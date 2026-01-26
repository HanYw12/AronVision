package com.uisrael.embutidos.infraestructura.presistencia.adaptadores;

import java.util.List;
import java.util.Optional;


import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;
import com.uisrael.embutidos.dominio.repositorios.IProductoInsumoRepositorio;
import com.uisrael.embutidos.infraestructura.presistencia.jpa.ProductoInsumoJpa;
import com.uisrael.embutidos.infraestructura.presistencia.mapeadores.IProductoInsumoJpaMapper;
import com.uisrael.embutidos.infraestructura.respositorios.ProductoInsumoJpaRepositorio;

public class ProductoInsumoRepositorioImpl implements IProductoInsumoRepositorio {

    private final ProductoInsumoJpaRepositorio jpaRepository;
    private final IProductoInsumoJpaMapper entityMapper;

    public ProductoInsumoRepositorioImpl(ProductoInsumoJpaRepositorio jpaRepository,
            IProductoInsumoJpaMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public ProductoInsumo guardar(ProductoInsumo productoInsumo) {
        ProductoInsumoJpa entity = entityMapper.toEntity(productoInsumo);
        ProductoInsumoJpa guardado = jpaRepository.save(entity);
        return entityMapper.toDomain(guardado);
    }

    @Override
    public Optional<ProductoInsumo> buscarPorId(long idProductoInsumo) {
        return jpaRepository.findById(idProductoInsumo)
                .map(entityMapper::toDomain);
    }

    @Override
    public List<ProductoInsumo> listarTodos() {
        return jpaRepository.findAll()
                .stream()
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public void eliminar(long idProductoInsumo) {
        jpaRepository.deleteById(idProductoInsumo);
    }
}
