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

import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.ActualizarTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.BuscarTipoDetallePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.CrearTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.EliminarTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.ListarTipoDetallesCasoUso;
import com.pisip.hanvision.dominio.entidades.TipoDetalle;
import com.pisip.hanvision.presentacion.dto.request.TipoDetalleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoDetalleResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.TipoDetalleDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/tipo-detalles")
public class TipoDetalleController {

    private final CrearTipoDetalleCasoUso crear;
    private final ListarTipoDetallesCasoUso listar;
    private final BuscarTipoDetallePorIdCasoUso buscarPorId;
    private final ActualizarTipoDetalleCasoUso actualizar;
    private final EliminarTipoDetalleCasoUso eliminar;

    private final TipoDetalleDtoMapper mapper;

    public TipoDetalleController(
            CrearTipoDetalleCasoUso crear,
            ListarTipoDetallesCasoUso listar,
            BuscarTipoDetallePorIdCasoUso buscarPorId,
            ActualizarTipoDetalleCasoUso actualizar,
            EliminarTipoDetalleCasoUso eliminar,
            TipoDetalleDtoMapper mapper) {
        this.crear = crear;
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.actualizar = actualizar;
        this.eliminar = eliminar;
        this.mapper = mapper;
    }

    @PostMapping("/crear")
    public ResponseEntity<ApiResponseDto<TipoDetalleResponseDto>> crear(
            @RequestBody TipoDetalleRequestDto request,
            HttpServletRequest httpRequest) {
        TipoDetalle dominio = mapper.aDominio(request);
        TipoDetalle creado = crear.ejecutar(dominio);
        var dto = mapper.aDto(creado);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                        httpRequest.getRequestURI()));
    }

    @GetMapping("/listar")
    public ResponseEntity<ApiResponseDto<List<TipoDetalleResponseDto>>> listar(HttpServletRequest httpRequest) {
        var data = listar.ejecutar().stream().map(mapper::aDto).toList();
        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<TipoDetalleResponseDto>> buscarPorId(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        var td = buscarPorId.ejecutar(id);
        var dto = mapper.aDto(td);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<TipoDetalleResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody TipoDetalleRequestDto request,
            HttpServletRequest httpRequest) {
        TipoDetalle cambios = mapper.aDominio(request);
        TipoDetalle actualizado = actualizar.ejecutar(id, cambios);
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