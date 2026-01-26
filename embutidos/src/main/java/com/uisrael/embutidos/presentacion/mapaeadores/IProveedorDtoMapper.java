package com.uisrael.embutidos.presentacion.mapaeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.Proveedor;
import com.uisrael.embutidos.presentacion.dto.reponse.ProveedorResponseDTO;
import com.uisrael.embutidos.presentacion.dto.request.ProveedorRequestDTO;

@Mapper(componentModel = "spring")
public interface IProveedorDtoMapper {

    // de DTO Request a entidad de dominio
    Proveedor toDomain(ProveedorRequestDTO dto);

    // de entidad de dominio a DTO Response
    ProveedorResponseDTO toResponseDto(Proveedor proveedor);
}
