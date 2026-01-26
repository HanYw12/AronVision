package com.uisrael.embutidos.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;


import com.uisrael.embutidos.aplicacion.casosuso.entradas.IProductoInsumoCasoUso;
import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;
import com.uisrael.embutidos.dominio.repositorios.IProductoInsumoRepositorio;

public class ProductoInsumoCasoUsoImpl implements IProductoInsumoCasoUso {

    private final IProductoInsumoRepositorio productoRepositorio;

    public ProductoInsumoCasoUsoImpl(IProductoInsumoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    @Override
    public ProductoInsumo crear(ProductoInsumo productoInsumo) {
        // Aquí podrías validar: codigo único, costo >= 0, etc.
        return productoRepositorio.guardar(productoInsumo);
    }

    @Override
    public Optional<ProductoInsumo> buscarPorId(long idProductoInsumo) {
        return productoRepositorio.buscarPorId(idProductoInsumo);
    }

    @Override
    public List<ProductoInsumo> listarTodos() {
        return productoRepositorio.listarTodos();
    }

    @Override
    public ProductoInsumo actualizar(long idProductoInsumo, ProductoInsumo productoInsumo) {
        Optional<ProductoInsumo> existente = productoRepositorio.buscarPorId(idProductoInsumo);
        if (existente.isEmpty()) {
            throw new RuntimeException("Producto/Insumo no encontrado con id: " + idProductoInsumo);
        }

        ProductoInsumo actualizado = new ProductoInsumo(
                idProductoInsumo,
                productoInsumo.getCodigo(),
                productoInsumo.getNombre(),
                productoInsumo.getUnidadMedida(),
                productoInsumo.getCostoReferencial(),
                productoInsumo.isPerecible(),
                productoInsumo.isActivo());

        return productoRepositorio.guardar(actualizado);
    }

    @Override
    public void eliminar(long idProductoInsumo) {
        productoRepositorio.eliminar(idProductoInsumo);
    }
}
