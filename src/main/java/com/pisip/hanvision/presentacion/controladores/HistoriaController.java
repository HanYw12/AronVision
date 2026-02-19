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

import com.pisip.hanvision.aplicacion.casouso.entrada.historia.ActualizarHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.BuscarHistoriaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.CrearHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.EliminarHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.ListarHistoriasCasoUso;
import com.pisip.hanvision.dominio.entidades.Historia;
import com.pisip.hanvision.presentacion.dto.request.HistoriaRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.HistoriaResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.HistoriaDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/historias")
public class HistoriaController {

        private final CrearHistoriaCasoUso crear;
        private final ListarHistoriasCasoUso listar;
        private final BuscarHistoriaPorIdCasoUso buscarPorId;
        private final ActualizarHistoriaCasoUso actualizar;
        private final EliminarHistoriaCasoUso eliminar;

        private final HistoriaDtoMapper mapper;

        public HistoriaController(
                        CrearHistoriaCasoUso crear,
                        ListarHistoriasCasoUso listar,
                        BuscarHistoriaPorIdCasoUso buscarPorId,
                        ActualizarHistoriaCasoUso actualizar,
                        EliminarHistoriaCasoUso eliminar,
                        HistoriaDtoMapper mapper) {
                this.crear = crear;
                this.listar = listar;
                this.buscarPorId = buscarPorId;
                this.actualizar = actualizar;
                this.eliminar = eliminar;
                this.mapper = mapper;
        }

        @PostMapping("/crear")
        public ResponseEntity<ApiResponseDto<HistoriaResponseDto>> crear(
                        @RequestBody HistoriaRequestDto request,
                        HttpServletRequest httpRequest) {
                if (request.getFechaAtencion() == null) {
                        request.setFechaAtencion(LocalDateTime.now());
                }
                Historia dominio = mapper.aDominio(request);
                Historia creado = crear.ejecutar(dominio);
                var dto = mapper.aDto(creado);

                return ResponseEntity.status(HttpStatus.CREATED).body(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
                                                httpRequest.getRequestURI()));
        }

        @GetMapping("/listar")
        public ResponseEntity<ApiResponseDto<List<HistoriaResponseDto>>> listar(HttpServletRequest httpRequest) {
                var data = listar.ejecutar().stream().map(mapper::aDto).toList();
                return ResponseEntity.ok(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data,
                                                httpRequest.getRequestURI()));
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponseDto<HistoriaResponseDto>> buscarPorId(
                        @PathVariable Long id,
                        HttpServletRequest httpRequest) {
                Historia h = buscarPorId.ejecutar(id);
                HistoriaResponseDto dto = mapper.aDto(h);
                return ResponseEntity
                                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto,
                                                httpRequest.getRequestURI()));
        }

        @PutMapping("/{id}")
        public ResponseEntity<ApiResponseDto<HistoriaResponseDto>> actualizar(
                        @PathVariable Long id,
                        @RequestBody HistoriaRequestDto request,
                        HttpServletRequest httpRequest) {
                Historia cambios = mapper.aDominio(request);
                Historia actualizado = actualizar.ejecutar(id, cambios);
                var dto = mapper.aDto(actualizado);
                return ResponseEntity
                                .ok(new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto,
                                                httpRequest.getRequestURI()));
        }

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
