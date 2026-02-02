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

import com.pisip.hanvision.aplicacion.casouso.entrada.role.ActualizarRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.BuscarRolePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.CrearRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.EliminarRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.ListarRolesCasoUso;
import com.pisip.hanvision.dominio.entidades.Role;
import com.pisip.hanvision.presentacion.dto.request.RoleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.RoleResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.RoleDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final CrearRoleCasoUso crear;
    private final ListarRolesCasoUso listar;
    private final BuscarRolePorIdCasoUso buscarPorId;
    private final ActualizarRoleCasoUso actualizar;
    private final EliminarRoleCasoUso eliminar;

    private final RoleDtoMapper mapper;

    public RoleController(
            CrearRoleCasoUso crear,
            ListarRolesCasoUso listar,
            BuscarRolePorIdCasoUso buscarPorId,
            ActualizarRoleCasoUso actualizar,
            EliminarRoleCasoUso eliminar,
            RoleDtoMapper mapper) {
        this.crear = crear;
        this.listar = listar;
        this.buscarPorId = buscarPorId;
        this.actualizar = actualizar;
        this.eliminar = eliminar;
        this.mapper = mapper;
    }

    @PostMapping("/crear")
    public ResponseEntity<ApiResponseDto<RoleResponseDto>> crear(
            @RequestBody RoleRequestDto request,
            HttpServletRequest httpRequest) {
        Role dominio = mapper.aDominio(request);
        Role creado = crear.ejecutar(dominio);
        RoleResponseDto dto = mapper.aDto(creado);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                        httpRequest.getRequestURI()));
    }

    @GetMapping("/listar")
    public ResponseEntity<ApiResponseDto<List<RoleResponseDto>>> listar(HttpServletRequest httpRequest) {
        var data = listar.ejecutar().stream().map(mapper::aDto).toList();

        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<RoleResponseDto>> buscarPorId(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        var r = buscarPorId.ejecutar(id);
        var dto = mapper.aDto(r);

        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<RoleResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody RoleRequestDto request,
            HttpServletRequest httpRequest) {
        Role cambios = mapper.aDominio(request);
        Role actualizado = actualizar.ejecutar(id, cambios);
        RoleResponseDto dto = mapper.aDto(actualizado);

        return ResponseEntity.ok(
                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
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
