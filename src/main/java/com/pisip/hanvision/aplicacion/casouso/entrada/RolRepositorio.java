package com.pisip.hanvision.aplicacion.casouso.entrada;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;

public interface RolRepositorio {
    Optional<RoleJpa> findByNombre(String nombre);

    List<RoleJpa> findAllByNombreIn(Collection<String> nombres);
}
