package com.uisrael.embutidos.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.embutidos.aplicacion.casosuso.entradas.IProductoInsumoCasoUso;
import com.uisrael.embutidos.dominio.entidades.ProductoInsumo;
import com.uisrael.embutidos.presentacion.dto.reponse.ProductoInsumoResponseDTO;
import com.uisrael.embutidos.presentacion.dto.request.ProductoInsumoRequestDTO;
import com.uisrael.embutidos.presentacion.mapaeadores.IProductoInsumoDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/producto-insumo")
public class ProductoInsumoControlador {

    private final IProductoInsumoCasoUso productoUseCase;
    private final IProductoInsumoDtoMapper mapper;

    public ProductoInsumoControlador(IProductoInsumoCasoUso productoUseCase,
            IProductoInsumoDtoMapper mapper) {
        this.productoUseCase = productoUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public ProductoInsumoResponseDTO crear(@Valid @RequestBody ProductoInsumoRequestDTO request) {
        return mapper.toResponseDto(productoUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ProductoInsumoResponseDTO> listar() {
        return productoUseCase.listarTodos()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoInsumoResponseDTO> buscarPorId(@PathVariable long id) {
        return productoUseCase.buscarPorId(id)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoInsumoResponseDTO> actualizar(@PathVariable long id,
            @Valid @RequestBody ProductoInsumoRequestDTO request) {
        ProductoInsumo actualizado = productoUseCase.actualizar(id, mapper.toDomain(request));
        return ResponseEntity.ok(mapper.toResponseDto(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable long id) {
        productoUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
