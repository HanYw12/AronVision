package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.pisip.hanvision.aplicacion.casouso.entrada.RolRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.jpa.RoleJpa;
import com.pisip.hanvision.infraestructura.repositorios.RolSpringDataJpaRepository;

public class RolRepositorioAdapter implements RolRepositorio {

    private final RolSpringDataJpaRepository jpaRepository;

    public RolRepositorioAdapter(RolSpringDataJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<RoleJpa> findByNombre(String nombre) {
        return jpaRepository.findByNombre(nombre);
    }

    @Override
    public List<RoleJpa> findAllByNombreIn(Collection<String> nombres) {
        return jpaRepository.findAllByNombreIn(nombres);
    }
}