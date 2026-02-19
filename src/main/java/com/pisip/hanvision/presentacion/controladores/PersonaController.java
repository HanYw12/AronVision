package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.persona.BuscarPersonaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.persona.CrearPersonaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.persona.EliminarPersonaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.persona.ListarPersonasCasoUso;
import com.pisip.hanvision.dominio.entidades.Persona;
import com.pisip.hanvision.presentacion.dto.request.PersonaRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.PersonaResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.PersonaDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

	private final CrearPersonaCasoUso crear;
	private final ListarPersonasCasoUso listar;
	private final BuscarPersonaPorIdCasoUso buscarPorId;
	private final EliminarPersonaCasoUso eliminar;

	private final PersonaDtoMapper mapper;

	public PersonaController(
			CrearPersonaCasoUso crear,
			ListarPersonasCasoUso listar,
			BuscarPersonaPorIdCasoUso buscarPorId,
			EliminarPersonaCasoUso eliminar,
			PersonaDtoMapper mapper) {
		this.crear = crear;
		this.listar = listar;
		this.buscarPorId = buscarPorId;
		this.eliminar = eliminar;
		this.mapper = mapper;
	}

	@PostMapping("/crear")
	public ResponseEntity<ApiResponseDto<PersonaResponseDto>> crear(@RequestBody PersonaRequestDto request,
			HttpServletRequest httpRequest) {

		// 1️ Request → Dominio
		Persona persona = mapper.aDominio(request);

		// 2 Ejecutar caso de uso
		Persona creado = crear.ejecutar(persona);

		// 3️ Dominio → Response DTO
		PersonaResponseDto responseDto = mapper.aDto(creado);

		// 4️ Envolver en ApiResponseDto
		ApiResponseDto<PersonaResponseDto> response = new ApiResponseDto<>(LocalDateTime.now(),
				HttpStatus.CREATED.value(), responseDto, httpRequest.getRequestURI());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/listar")
	public ResponseEntity<ApiResponseDto<List<PersonaResponseDto>>> listar(HttpServletRequest httpRequest) {
		var data = listar.ejecutar().stream().map(mapper::aDto).toList();

		return ResponseEntity.ok(
				new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), data, httpRequest.getRequestURI()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponseDto<PersonaResponseDto>> buscarPorId(
			@PathVariable Long id,
			HttpServletRequest httpRequest) {
		var u = buscarPorId.ejecutar(id);
		var dto = mapper.aDto(u);

		return ResponseEntity.ok(
				new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), dto, httpRequest.getRequestURI()));
	}

	// @PutMapping("/{id}")
	// public ResponseEntity<ApiResponseDto<PersonaResponseDto>> actualizar(
	// @PathVariable Long id,
	// @RequestBody PersonaRequestDto request,
	// HttpServletRequest httpRequest) {
	// Persona cambios = mapper.aDominio(request);
	// Persona actualizado = actualizar.ejecutar(id, cambios);
	// PersonaResponseDto dto = mapper.aDto(actualizado);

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
				new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(), null, httpRequest.getRequestURI()));
	}
}
