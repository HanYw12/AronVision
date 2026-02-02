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

import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.ActualizarHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.BuscarHistoriaDetallePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.CrearHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.EliminarHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.ListarHistoriaDetallesCasoUso;
import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;
import com.pisip.hanvision.presentacion.dto.request.HistoriaDetalleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaDetalleResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.HistoriaDetalleDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/historia-detalles")
public class HistoriaDetalleController {

    private final CrearHistoriaDetalleCasoUso crear;
    private final ListarHistoriaDetallesCasoUso listar;
    private final BuscarHistoriaDetallePorIdCasoUso buscarPorId;
    private final ActualizarHistoriaDetalleCasoUso actualizar;
    private final EliminarHistoriaDetalleCasoUso eliminar;

    private final HistoriaDetalleDtoMapper mapper;

    public HistoriaDetalleController(
            CrearHistoriaDetalleCasoUso crear,
            ListarHistoriaDetallesCasoUso listar,
            BuscarHistoriaDetallePorIdCasoUso buscarPorId,
            ActualizarHistoriaDetalleCasoUso actualizar,
            EliminarHistoriaDetalleCasoUso eliminar,
            HistoriaDetalleDtoMapper mapper) {
        this.crear = crear;
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.actualizar = actualizar;
        this.eliminar = eliminar;
        this.mapper = mapper;
    }

    @PostMapping("/crear")
    public ResponseEntity<ApiResponseDto<HistoriaDetalleResponseDto>> crear(
            @RequestBody HistoriaDetalleRequestDto request,
            HttpServletRequest httpRequest) {
        HistoriaDetalle dominio = mapper.aDominio(request);
        HistoriaDetalle creado = crear.ejecutar(dominio);
        var dto = mapper.aDto(creado);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                        httpRequest.getRequestURI()));
    }

    @GetMapping("/listar")
    public ResponseEntity<ApiResponseDto<List<HistoriaDetalleResponseDto>>> listar(HttpServletRequest httpRequest) {
        var data = listar.ejecutar().stream().map(mapper::aDto).toList();
        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<HistoriaDetalleResponseDto>> buscarPorId(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        var d = buscarPorId.ejecutar(id);
        var dto = mapper.aDto(d);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<HistoriaDetalleResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody HistoriaDetalleRequestDto request,
            HttpServletRequest httpRequest) {
        HistoriaDetalle cambios = mapper.aDominio(request);
        HistoriaDetalle actualizado = actualizar.ejecutar(id, cambios);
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
