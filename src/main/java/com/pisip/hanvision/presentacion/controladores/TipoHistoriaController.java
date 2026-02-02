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

import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.ActualizarTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.BuscarTipoHistoriaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.CrearTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.EliminarTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.ListarTipoHistoriasCasoUso;
import com.pisip.hanvision.dominio.entidades.TipoHistoria;
import com.pisip.hanvision.presentacion.dto.request.TipoHistoriaRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.TipoHistoriaResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.TipoHistoriaDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/tipo-historias")
public class TipoHistoriaController {

    private final CrearTipoHistoriaCasoUso crear;
    private final ListarTipoHistoriasCasoUso listar;
    private final BuscarTipoHistoriaPorIdCasoUso buscarPorId;
    private final ActualizarTipoHistoriaCasoUso actualizar;
    private final EliminarTipoHistoriaCasoUso eliminar;

    private final TipoHistoriaDtoMapper mapper;

    public TipoHistoriaController(
            CrearTipoHistoriaCasoUso crear,
            ListarTipoHistoriasCasoUso listar,
            BuscarTipoHistoriaPorIdCasoUso buscarPorId,
            ActualizarTipoHistoriaCasoUso actualizar,
            EliminarTipoHistoriaCasoUso eliminar,
            TipoHistoriaDtoMapper mapper) {
        this.crear = crear;
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.actualizar = actualizar;
        this.eliminar = eliminar;
        this.mapper = mapper;
    }

    @PostMapping("/crear")
    public ResponseEntity<ApiResponseDto<TipoHistoriaResponseDto>> crear(
            @RequestBody TipoHistoriaRequestDto request,
            HttpServletRequest httpRequest) {
        TipoHistoria dominio = mapper.aDominio(request);
        TipoHistoria creado = crear.ejecutar(dominio);
        TipoHistoriaResponseDto dto = mapper.aDto(creado);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                        httpRequest.getRequestURI()));
    }

    @GetMapping("/listar")
    public ResponseEntity<ApiResponseDto<List<TipoHistoriaResponseDto>>> listar(HttpServletRequest httpRequest) {
        var data = listar.ejecutar().stream().map(mapper::aDto).toList();
        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<TipoHistoriaResponseDto>> buscarPorId(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        var th = buscarPorId.ejecutar(id);
        var dto = mapper.aDto(th);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<TipoHistoriaResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody TipoHistoriaRequestDto request,
            HttpServletRequest httpRequest) {
        TipoHistoria cambios = mapper.aDominio(request);
        TipoHistoria actualizado = actualizar.ejecutar(id, cambios);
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