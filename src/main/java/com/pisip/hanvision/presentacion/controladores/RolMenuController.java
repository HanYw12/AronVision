package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.BuscarRolMenuPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.CrearRolMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.EliminarRolMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.ListarRolMenusCasoUso;
import com.pisip.hanvision.dominio.entidades.RolMenu;
import com.pisip.hanvision.presentacion.dto.request.RolMenuRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.RolMenuResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.RolMenuDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/rolmenus")
public class RolMenuController {

        private final CrearRolMenuCasoUso crear;
        private final ListarRolMenusCasoUso listar;
        private final BuscarRolMenuPorIdCasoUso buscarPorId;
        private final EliminarRolMenuCasoUso eliminar;

        private final RolMenuDtoMapper mapper;

        public RolMenuController(
                        CrearRolMenuCasoUso crear,
                        ListarRolMenusCasoUso listar,
                        BuscarRolMenuPorIdCasoUso buscarPorId,
                        EliminarRolMenuCasoUso eliminar,
                        RolMenuDtoMapper mapper) {
                this.crear = crear;
                this.listar = listar;
                this.buscarPorId = buscarPorId;
                this.eliminar = eliminar;
                this.mapper = mapper;
        }

        @PostMapping("/crear")
        public ResponseEntity<ApiResponseDto<RolMenuResponseDto>> crear(
                        @RequestBody RolMenuRequestDto request,
                        HttpServletRequest httpRequest) {

                RolMenu dominio = mapper.aDominio(request);
                RolMenu creado = crear.ejecutar(dominio);
                var dto = mapper.aDto(creado);

                return ResponseEntity.status(HttpStatus.CREATED).body(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                                                httpRequest.getRequestURI()));
        }

        @PostMapping("/crear-bulk")
        public ResponseEntity<ApiResponseDto<List<RolMenuResponseDto>>> crearBulk(
                        @RequestBody List<RolMenuRequestDto> request,
                        HttpServletRequest httpRequest) {

                // Convertir cada DTO a dominio y guardar
                List<RolMenuResponseDto> dtos = request.stream()
                                .map(mapper::aDominio) // DTO -> Dominio
                                .map(crear::ejecutar) // Guardar cada dominio
                                .map(mapper::aDto) // Dominio -> DTO de respuesta
                                .collect(Collectors.toList());

                return ResponseEntity.status(HttpStatus.CREATED).body(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dtos,
                                                httpRequest.getRequestURI()));
        }

        @GetMapping("/listar")
        public ResponseEntity<ApiResponseDto<List<RolMenuResponseDto>>> listar(HttpServletRequest httpRequest) {
                var data = listar.ejecutar().stream().map(mapper::aDto).toList();
                return ResponseEntity.ok(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data,
                                                httpRequest.getRequestURI()));
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponseDto<List<RolMenuResponseDto>>> buscarPorId(
                        @PathVariable Long id,
                        HttpServletRequest httpRequest) {

                var rm = buscarPorId.ejecutar(id);
                var dto = rm.stream().map(mapper::aDto).toList();

                return ResponseEntity.ok(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto,
                                                httpRequest.getRequestURI()));
        }

        // @PutMapping("/{id}")
        // public ResponseEntity<ApiResponseDto<RolMenuResponseDto>> actualizar(
        // @PathVariable Long id,
        // @RequestBody RolMenuRequestDto request,
        // HttpServletRequest httpRequest) {

        // RolMenu cambios = mapper.aDominio(request);
        // RolMenu actualizado = actualizar.ejecutar(id, cambios);
        // var dto = mapper.aDto(actualizado);

        // return ResponseEntity.ok(
        // new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto,
        // httpRequest.getRequestURI()));
        // }

        @DeleteMapping("/{id}")
        public ResponseEntity<ApiResponseDto<Void>> eliminar(
                        @PathVariable Long id,
                        HttpServletRequest httpRequest) {

                eliminar.ejecutar(id);

                return ResponseEntity.ok(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), null,
                                                httpRequest.getRequestURI()));
        }
}