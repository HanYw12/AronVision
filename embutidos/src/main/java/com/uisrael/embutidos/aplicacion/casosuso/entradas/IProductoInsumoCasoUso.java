package com.uisrael.embutidos.aplicacion.casosuso.entradas;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;

public interface IProductoInsumoCasoUso {

    ProductoInsumo crear(ProductoInsumo productoInsumo);

    Optional<ProductoInsumo> buscarPorId(long idProductoInsumo);

    List<ProductoInsumo> listarTodos();

    ProductoInsumo actualizar(long idProductoInsumo, ProductoInsumo productoInsumo);

    void eliminar(long idProductoInsumo);
}
