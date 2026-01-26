package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.infraestructura.persistencia.jpa.UsuarioJpa;

@Mapper(componentModel = "spring")
public interface UsuarioJpaMapper {

	Usuario toDomain(UsuarioJpa entity);

	UsuarioJpa toEntityJpa(Usuario proveedor);
}