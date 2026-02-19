package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.ActualizarUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.BuscarUserRolePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.CrearUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.EliminarUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.ListarUserRolesCasoUso;
import com.pisip.hanvision.dominio.entidades.UserRole;
import com.pisip.hanvision.presentacion.dto.request.UserRoleRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UserRoleResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.UserRoleDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

        private final CrearUserRoleCasoUso crear;
        private final ListarUserRolesCasoUso listar;
        private final BuscarUserRolePorIdCasoUso buscarPorId;
        private final ActualizarUserRoleCasoUso actualizar;
        private final EliminarUserRoleCasoUso eliminar;

        private final UserRoleDtoMapper mapper;

        public UserRoleController(
                        CrearUserRoleCasoUso crear,
                        ListarUserRolesCasoUso listar,
                        BuscarUserRolePorIdCasoUso buscarPorId,
                        ActualizarUserRoleCasoUso actualizar,
                        EliminarUserRoleCasoUso eliminar,
                        UserRoleDtoMapper mapper) {
                this.crear = crear;
                this.listar = listar;
                this.buscarPorId = buscarPorId;
                this.actualizar = actualizar;
                this.eliminar = eliminar;
                this.mapper = mapper;
        }

        @PostMapping("/crear")
        public ResponseEntity<ApiResponseDto<UserRoleResponseDto>> crear(
                        @RequestBody UserRoleRequestDto request,
                        HttpServletRequest httpRequest) {
                List<UserRole> dominios = mapper.aDominio(request);

                List<UserRole> creados = new ArrayList<>();
                for (UserRole dominio : dominios) {
                        try {
                                // Ejecutar creación para cada UserRole
                                if (dominio.getRole() != null) {
                                        UserRole creado = crear.ejecutar(dominio);
                                        creados.add(creado);
                                }
                        } catch (Exception e) {
                                // Manejar error para este dominio específico
                                // Puedes decidir si continuar o detener la ejecución
                                throw new IllegalArgumentException("Error al crear UserRole: " + e.getMessage());
                        }
                }
                UserRoleResponseDto dto = mapper.aDto(creados);

                return ResponseEntity.status(HttpStatus.CREATED).body(
                                new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.CREATED.value(), dto,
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