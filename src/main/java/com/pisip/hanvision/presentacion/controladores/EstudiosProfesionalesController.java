package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;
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
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.ActualizarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.BuscarEstudiosProfesionalesPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.CrearEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.EliminarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.ListarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.dominio.entidades.EstudiosProfesionales;
import com.pisip.hanvision.presentacion.dto.request.EstudiosProfesionalesRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.EstudiosProfesionalesResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.EstudiosProfesionalesDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/estudios-profesionales")
public class EstudiosProfesionalesController {

    private final CrearEstudiosProfesionalesCasoUso crear;
    private final ListarEstudiosProfesionalesCasoUso listar;
    private final BuscarEstudiosProfesionalesPorIdCasoUso buscarPorId;
    private final ActualizarEstudiosProfesionalesCasoUso actualizar;
    private final EliminarEstudiosProfesionalesCasoUso eliminar;

    private final EstudiosProfesionalesDtoMapper mapper;

    public EstudiosProfesionalesController(
            CrearEstudiosProfesionalesCasoUso crear,
            ListarEstudiosProfesionalesCasoUso listar,
            BuscarEstudiosProfesionalesPorIdCasoUso buscarPorId,
            ActualizarEstudiosProfesionalesCasoUso actualizar,
            EliminarEstudiosProfesionalesCasoUso eliminar,
            EstudiosProfesionalesDtoMapper mapper) {
        this.crear = crear;
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.actualizar = actualizar;
        this.eliminar = eliminar;
        this.mapper = mapper;
    }

    @PostMapping("/crear")
    public ResponseEntity<ApiResponseDto<EstudiosProfesionalesResponseDto>> crear(
            @RequestBody EstudiosProfesionalesRequestDto request,
            HttpServletRequest httpRequest) {
        EstudiosProfesionales dominio = mapper.aDominio(request);
        EstudiosProfesionales creado = crear.ejecutar(dominio);
        var dto = mapper.aDto(creado);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                        httpRequest.getRequestURI()));
    }

    @GetMapping("/listar")
    public ResponseEntity<ApiResponseDto<List<EstudiosProfesionalesResponseDto>>> listar(
            HttpServletRequest httpRequest) {
        var data = listar.ejecutar().stream().map(mapper::aDto).toList();
        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<EstudiosProfesionalesResponseDto>> buscarPorId(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        var e = buscarPorId.ejecutar(id);
        var dto = mapper.aDto(e);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<EstudiosProfesionalesResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody EstudiosProfesionalesRequestDto request,
            HttpServletRequest httpRequest) {
        EstudiosProfesionales cambios = mapper.aDominio(request);
        EstudiosProfesionales actualizado = actualizar.ejecutar(id, cambios);
        var dto = mapper.aDto(actualizado);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> eliminar(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        eliminar.ejecutar(id);
        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), null, httpRequest.getRequestURI()));
    }
}