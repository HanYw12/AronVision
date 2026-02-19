package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CambiarContraseniaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.LoginCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.RecuperarContraseniaCasoUso;
import com.pisip.hanvision.dominio.entidades.CambioContrasenia;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.presentacion.dto.request.CambiarPasswordDtoRequest;
import com.pisip.hanvision.presentacion.dto.request.LoginRequestDto;
import com.pisip.hanvision.presentacion.dto.request.RecuperarContraseniaDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;
import com.pisip.hanvision.presentacion.dto.response.UsuarioResponseDto;
import com.pisip.hanvision.presentacion.mapeadores.CambioContraseniaDtoMapper;
import com.pisip.hanvision.presentacion.mapeadores.UsuarioDtoMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final LoginCasoUso loginCasoUso;
	private final CambiarContraseniaCasoUso cambiarContraseniaCasoUso;
	private final RecuperarContraseniaCasoUso recuperarContraseniaCasoUso;

	private final UsuarioDtoMapper mapper;
	private final CambioContraseniaDtoMapper mapperContrasenia;

	public AuthController(LoginCasoUso loginCasoUso, UsuarioDtoMapper mapper,
			CambiarContraseniaCasoUso cambiarContraseniaCasoUso, CambioContraseniaDtoMapper mapperContrasenia,
			RecuperarContraseniaCasoUso recuperarContraseniaCasoUso) {
		this.loginCasoUso = loginCasoUso;
		this.mapper = mapper;
		this.cambiarContraseniaCasoUso = cambiarContraseniaCasoUso;
		this.mapperContrasenia = mapperContrasenia;
		this.recuperarContraseniaCasoUso = recuperarContraseniaCasoUso;
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponseDto<UsuarioResponseDto>> login(@RequestBody LoginRequestDto request,
			HttpServletRequest httpRequest) {

		// 1) Request -> (input del caso de uso)
		// LoginResult result = loginCasoUso.ejecutar(request.username,
		// request.password);

		// // 2) Envolver en ApiResponseDto
		// ApiResponseDto<LoginResult> response = new
		// ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
		// result, httpRequest.getRequestURI());

		Usuario result = loginCasoUso.ejecutar(request.username, request.password);

		UsuarioResponseDto usuarioResponseDto = mapper.aDto(result);

		// 2) Envolver en ApiResponseDto
		ApiResponseDto<UsuarioResponseDto> response = new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
				usuarioResponseDto, httpRequest.getRequestURI());

		return ResponseEntity.ok(response);
	}

	@PostMapping("/cambiar-contrasenia")
	public ResponseEntity<ApiResponseDto<UsuarioResponseDto>> cambiarContrasenia(
			@RequestBody CambiarPasswordDtoRequest request,
			HttpServletRequest httpRequest) {
		CambioContrasenia cambioContrasenia = mapperContrasenia.aDominio(request);
		Usuario result = cambiarContraseniaCasoUso.ejecutar(cambioContrasenia);
		UsuarioResponseDto usuarioResponseDto = mapper.aDto(result);
		// 2) Envolver en ApiResponseDto
		ApiResponseDto<UsuarioResponseDto> response = new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
				usuarioResponseDto, httpRequest.getRequestURI());

		return ResponseEntity.ok(response);
	}

	@PostMapping("/recuperar-contrasenia")
	public ResponseEntity<ApiResponseDto<String>> recuperarContrasenia(
			@RequestBody RecuperarContraseniaDto request,
			HttpServletRequest httpRequest) {
		recuperarContraseniaCasoUso.ejecutar(request);
		// 2) Envolver en ApiResponseDto
		ApiResponseDto<String> response = new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
				"Correo Enviado con exito", httpRequest.getRequestURI());

		return ResponseEntity.ok(response);
	}

	// @PostMapping("/signup")
	// public ResponseEntity<ApiResponseDto<LoginResult>> signup(@RequestBody
	// LoginRequestDto request,
	// HttpServletRequest httpRequest) {

	// // 1) Request -> (input del caso de uso)
	// LoginResult result = loginCasoUso.ejecutar(request.username,
	// request.password);

	// // 2) Envolver en ApiResponseDto
	// ApiResponseDto<LoginResult> response = new
	// ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
	// result, httpRequest.getRequestURI());

	// return ResponseEntity.ok(response);
	// }
	//
}