package com.uisrael.embutidos.presentacion.mapaeadores;

import org.mapstruct.Mapper;

import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;
import com.uisrael.embutidos.presentacion.dto.reponse.ProductoInsumoResponseDTO;
import com.uisrael.embutidos.presentacion.dto.request.ProductoInsumoRequestDTO;

@Mapper(componentModel = "spring")
public interface IProductoInsumoDtoMapper {

    // de DTO Request a entidad de dominio
    ProductoInsumo toDomain(ProductoInsumoRequestDTO dto);

    // de entidad de dominio a DTO Response
    ProductoInsumoResponseDTO toResponseDto(ProductoInsumo productoInsumo);
}
