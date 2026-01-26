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

import com.uisrael.embutidos.aplicacion.casosuso.entradas.IProveedorCasoUso;
import com.uisrael.embutidos.dominio.entidades.Proveedor;
import com.uisrael.embutidos.presentacion.dto.reponse.ProveedorResponseDTO;
import com.uisrael.embutidos.presentacion.dto.request.ProveedorRequestDTO;
import com.uisrael.embutidos.presentacion.mapaeadores.IProveedorDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/proveedor")
public class ProveedorControlador {

    private final IProveedorCasoUso proveedorUseCase;
    private final IProveedorDtoMapper mapper;

    public ProveedorControlador(IProveedorCasoUso proveedorUseCase, IProveedorDtoMapper mapper) {
        this.proveedorUseCase = proveedorUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public ProveedorResponseDTO crear(@Valid @RequestBody ProveedorRequestDTO request) {
        return mapper.toResponseDto(proveedorUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ProveedorResponseDTO> listar() {
        return proveedorUseCase.listarTodos()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponseDTO> buscarPorId(@PathVariable long id) {
        return proveedorUseCase.buscarPorId(id)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponseDTO> actualizar(@PathVariable long id,
            @Valid @RequestBody ProveedorRequestDTO request) {
        Proveedor actualizado = proveedorUseCase.actualizar(id, mapper.toDomain(request));
        return ResponseEntity.ok(mapper.toResponseDto(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable long id) {
        proveedorUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
