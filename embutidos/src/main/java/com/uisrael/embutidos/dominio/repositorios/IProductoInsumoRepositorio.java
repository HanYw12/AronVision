package com.uisrael.embutidos.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;

public interface IProductoInsumoRepositorio {

    ProductoInsumo guardar(ProductoInsumo productoInsumo);

    Optional<ProductoInsumo> buscarPorId(long idProductoInsumo);

    List<ProductoInsumo> listarTodos();

    void eliminar(long idProductoInsumo);
}