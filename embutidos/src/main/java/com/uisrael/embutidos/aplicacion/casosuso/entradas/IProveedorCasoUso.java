package com.uisrael.embutidos.aplicacion.casosuso.entradas;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.dominio.entidades.Proveedor;

public interface IProveedorCasoUso {

    Proveedor crear(Proveedor proveedor);

    Optional<Proveedor> buscarPorId(long idProveedor);

    List<Proveedor> listarTodos();

    Proveedor actualizar(long idProveedor, Proveedor proveedor);

    void eliminar(long idProveedor);
}
