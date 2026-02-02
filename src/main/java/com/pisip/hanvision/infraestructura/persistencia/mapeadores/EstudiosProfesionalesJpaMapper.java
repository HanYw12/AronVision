package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.infraestructura.persistencia.jpa.EstudiosProfesionalesJpa;

@Mapper(componentModel = "spring")
public interface EstudiosProfesionalesJpaMapper {

    EstudiosProfesionales toDomain(EstudiosProfesionalesJpa entity);

    EstudiosProfesionalesJpa toEntityJpa(EstudiosProfesionales domain);
}