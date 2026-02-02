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

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.ActualizarUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.BuscarUsuarioPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.EliminarUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.ListarUsuariosCasoUso;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.UsuarioRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.UsuarioDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

	private final CrearUsuarioCasoUso crear;
	private final ListarUsuariosCasoUso listar;
	private final BuscarUsuarioPorIdCasoUso buscarPorId;
	private final ActualizarUsuarioCasoUso actualizar;
	private final EliminarUsuarioCasoUso eliminar;

	private final UsuarioDtoMapper mapper;

	public UsuarioController(
			CrearUsuarioCasoUso crear,
			ListarUsuariosCasoUso listar,
			BuscarUsuarioPorIdCasoUso buscarPorId,
			ActualizarUsuarioCasoUso actualizar,
			EliminarUsuarioCasoUso eliminar,
			UsuarioDtoMapper mapper) {
		this.crear = crear;
		this.listar = listar;
		this.buscarPorId = buscarPorId;
		this.actualizar = actualizar;
		this.eliminar = eliminar;
		this.mapper = mapper;
	}

	@PostMapping("/crear")
	public ResponseEntity<ApiResponseDto<UsuarioResponseDto>> crear(@RequestBody UsuarioRequestDto request,
			HttpServletRequest httpRequest) {

		// 1️ Request → Dominio
		Usuario usuario = mapper.aDominio(request);

		// 2 Ejecutar caso de uso
		Usuario creado = crear.ejecutar(usuario);

		// 3️ Dominio → Response DTO
		UsuarioResponseDto responseDto = mapper.aDto(creado);

		// 4️ Envolver en ApiResponseDto
		ApiResponseDto<UsuarioResponseDto> response = new ApiResponseDto<>(LocalDateTime.now(),
				HttpStatus.CREATED.value(), responseDto, httpRequest.getRequestURI());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/listar")
	public ResponseEntity<ApiResponseDto<List<UsuarioResponseDto>>> listar(HttpServletRequest httpRequest) {
		var data = listar.ejecutar().stream().map(mapper::aDto).toList();

		return ResponseEntity.ok(
				new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponseDto<UsuarioResponseDto>> buscarPorId(
			@PathVariable Long id,
			HttpServletRequest httpRequest) {
		var u = buscarPorId.ejecutar(id);
		var dto = mapper.aDto(u);

		return ResponseEntity.ok(
				new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponseDto<UsuarioResponseDto>> actualizar(
			@PathVariable Long id,
			@RequestBody UsuarioRequestDto request,
			HttpServletRequest httpRequest) {
		Usuario cambios = mapper.aDominio(request);
		Usuario actualizado = actualizar.ejecutar(id, cambios);
		UsuarioResponseDto dto = mapper.aDto(actualizado);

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
