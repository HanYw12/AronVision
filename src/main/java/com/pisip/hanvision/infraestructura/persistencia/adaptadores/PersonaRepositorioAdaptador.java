package com.pisip.hanvision.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.dominio.repositorios.PersonaRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.jpa.PersonaJpa;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.PersonaJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.PersonaSpringDataJpaRepository;

public class PersonaRepositorioAdaptador implements PersonaRepositorio {

    private final PersonaSpringDataJpaRepository repo;
    private final PersonaJpaMapper mapper;

    public PersonaRepositorioAdaptador(PersonaSpringDataJpaRepository repo, PersonaJpaMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public Persona guardar(Persona Persona) {
        PersonaJpa entity = mapper.toEntityJpa(Persona);

        // ✅ setear el padre en la relación UserRole
        // if (entity.getUserRoles() != null) {
        // entity.getUserRoles().forEach(ur -> ur.setUser(entity));
        // }

        // // ✅ setear el padre en EstudiosProfesionales (si corresponde)
        // if (entity.getEstudiosProfesionales() != null) {
        // entity.getEstudiosProfesionales().forEach(e -> e.setPersona(entity));
        // }

        PersonaJpa saved = repo.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Persona> buscarPorId(Long id) {
        return repo.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Persona> buscarPorNombre(String username) {
        return repo.findByNombresContaining(username).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Persona> listar() {
        return repo.findAll().stream()
                .map(mapper::toDomain).toList();
    }

    @Override
    public List<Persona> buscarPorCedula(String username) {
        return repo.findByCedula(username).stream().map(mapper::toDomain).toList();
    }

}
