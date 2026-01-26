package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.CrearUsuarioCasoUso;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.UsuarioRequestDto;
import com.pisip.hanvision.presentacion.dto.UsuarioResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.UsuarioDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

	private final CrearUsuarioCasoUso crearUsuarioCasoUso;
	private final UsuarioDtoMapper mapper;

	public UsuarioController(CrearUsuarioCasoUso crearUsuarioCasoUso, UsuarioDtoMapper mapper) {
		this.mapper = mapper;
		this.crearUsuarioCasoUso = crearUsuarioCasoUso;
	}

	@PostMapping("/crear")
	public ResponseEntity<ApiResponseDto<UsuarioResponseDto>> crear(@RequestBody UsuarioRequestDto request,
			HttpServletRequest httpRequest) {

		// 1️ Request → Dominio
		Usuario usuario = mapper.aDominio(request);

		// 2 Ejecutar caso de uso
		Usuario creado = crearUsuarioCasoUso.ejecutar(usuario);

		// 3️ Dominio → Response DTO
		UsuarioResponseDto responseDto = mapper.aDto(creado);

		// 4️ Envolver en ApiResponseDto
		ApiResponseDto<UsuarioResponseDto> response = new ApiResponseDto<>(LocalDateTime.now(),
				HttpStatus.CREATED.value(), responseDto, httpRequest.getRequestURI());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

}
