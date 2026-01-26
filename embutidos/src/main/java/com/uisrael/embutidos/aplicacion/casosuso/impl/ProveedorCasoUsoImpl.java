package com.uisrael.embutidos.aplicacion.casosuso.impl;

import java.util.List;
import java.util.Optional;

import com.uisrael.embutidos.aplicacion.casosuso.entradas.IProveedorCasoUso;
import com.uisrael.embutidos.dominio.entidades.Proveedor;
import com.uisrael.embutidos.dominio.repositorios.IProveedorRepositorio;

public class ProveedorCasoUsoImpl implements IProveedorCasoUso {

    private final IProveedorRepositorio proveedorRepositorio;

    public ProveedorCasoUsoImpl(IProveedorRepositorio proveedorRepositorio) {
        this.proveedorRepositorio = proveedorRepositorio;
    }

    @Override
    public Proveedor crear(Proveedor proveedor) {
        // Aquí podrías validar: ruc no vacío, aprobado true/false, etc.
        return proveedorRepositorio.guardar(proveedor);
    }

    @Override
    public Optional<Proveedor> buscarPorId(long idProveedor) {
        return proveedorRepositorio.buscarPorId(idProveedor);
    }

    @Override
    public List<Proveedor> listarTodos() {
        return proveedorRepositorio.listarTodos();
    }

    @Override
    public Proveedor actualizar(long idProveedor, Proveedor proveedor) {
        // Validación mínima: si no existe, lanzar error (o manejar Optional)
        Optional<Proveedor> existente = proveedorRepositorio.buscarPorId(idProveedor);
        if (existente.isEmpty()) {
            throw new RuntimeException("Proveedor no encontrado con id: " + idProveedor);
        }

        // Mantener el id recibido por path
        Proveedor actualizado = new Proveedor(
                idProveedor,
                proveedor.getRuc(),
                proveedor.getRazonSocial(),
                proveedor.getTelefono(),
                proveedor.getEmail(),
                proveedor.getDireccion(),
                proveedor.isAprobado());

        return proveedorRepositorio.guardar(actualizado);
    }

    @Override
    public void eliminar(long idProveedor) {
        proveedorRepositorio.eliminar(idProveedor);
    }
}
