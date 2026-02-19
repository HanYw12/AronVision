package com.pisip.hanvision.presentacion.controladores;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pisip.hanvision.aplicacion.casouso.entrada.menu.BuscarMenuPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.CrearMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.EliminarMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.ListarMenusCasoUso;
import com.pisip.hanvision.presentacion.dto.request.MenuRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.MenuResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.MenuDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    private final CrearMenuCasoUso crear;
    private final ListarMenusCasoUso listar;
    private final BuscarMenuPorIdCasoUso buscarPorId;
    private final EliminarMenuCasoUso eliminar;
    private final MenuDtoMapper mapper;

    public MenuController(
            CrearMenuCasoUso crear,
            ListarMenusCasoUso listar,
            BuscarMenuPorIdCasoUso buscarPorId,
            EliminarMenuCasoUso eliminar,
            MenuDtoMapper mapper) {
        this.crear = crear;
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.eliminar = eliminar;
        this.mapper = mapper;
    }

    // ---------------------------------------
    // Listar todos los menús
    // ---------------------------------------
    @GetMapping
    public ResponseEntity<ApiResponseDto<List<MenuResponseDto>>> listar(HttpServletRequest httpRequest) {
        var res = listar.ejecutar().stream()
                .map(mapper::aDto)
                .toList();
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), res, httpRequest.getRequestURI()));
    }

    // ---------------------------------------
    // Buscar menú por ID
    // ---------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<MenuResponseDto>> buscarPorId(@PathVariable Long id,
            HttpServletRequest httpRequest) {
        var domain = buscarPorId.ejecutar(id);
        var dto = mapper.aDto(domain);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    // ---------------------------------------
    // Crear menú
    // ---------------------------------------
    @PostMapping("/crear")
    public ResponseEntity<ApiResponseDto<MenuResponseDto>> crear(@RequestBody MenuRequestDto req,
            HttpServletRequest httpRequest) {
        var domain = mapper.aDominio(req);
        var creado = crear.ejecutar(domain);
        var dto = mapper.aDto(creado);
        return ResponseEntity
                .created(URI.create("/api/menus/" + dto.getId()))
                .body(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                        httpRequest.getRequestURI()));
    }

    // ---------------------------------------
    // Eliminar menú
    // ---------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> eliminar(@PathVariable Long id, HttpServletRequest httpRequest) {
        eliminar.ejecutar(id);
        return ResponseEntity
                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), null,
                        httpRequest.getRequestURI()));
    }
}
