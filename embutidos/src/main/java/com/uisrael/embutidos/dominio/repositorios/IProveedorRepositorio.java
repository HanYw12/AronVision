package com.uisrael.embutidos.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.dominio.entidades.Proveedor;

public interface IProveedorRepositorio {

    Proveedor guardar(Proveedor proveedor);

    Optional<Proveedor> buscarPorId(long idProveedor);

    List<Proveedor> listarTodos();

    void eliminar(long idProveedor);
}