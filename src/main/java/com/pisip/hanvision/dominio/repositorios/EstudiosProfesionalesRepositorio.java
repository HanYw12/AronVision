package com.pisip.hanvision.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;

public interface EstudiosProfesionalesRepositorio {
    Optional<EstudiosProfesionales> buscarPorId(Long id);

    List<EstudiosProfesionales> listar();

    EstudiosProfesionales guardar(EstudiosProfesionales estudios);

    // void eliminarPorId(Long id);

    // boolean existePorId(Long id);
}
