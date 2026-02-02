package com.pisip.hanvision.presentacion.controladores;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.LoginCasoUso;
import com.pisip.hanvision.aplicacion.casouso.salida.LoginResult;
import com.pisip.hanvision.presentacion.dto.request.LoginRequestDto;
import com.pisip.hanvision.presentacion.dto.response.ApiResponseDto;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final LoginCasoUso loginCasoUso;

	public AuthController(LoginCasoUso loginCasoUso) {
		this.loginCasoUso = loginCasoUso;
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponseDto<LoginResult>> login(@RequestBody LoginRequestDto request,
			HttpServletRequest httpRequest) {

		// 1) Request -> (input del caso de uso)
		LoginResult result = loginCasoUso.ejecutar(request.username, request.password);

		// 2) Envolver en ApiResponseDto
		ApiResponseDto<LoginResult> response = new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
				result, httpRequest.getRequestURI());

		return ResponseEntity.ok(response);
	}

	@PostMapping("/signup")
	public ResponseEntity<ApiResponseDto<LoginResult>> signup(@RequestBody LoginRequestDto request,
			HttpServletRequest httpRequest) {

		// 1) Request -> (input del caso de uso)
		LoginResult result = loginCasoUso.ejecutar(request.username, request.password);

		// 2) Envolver en ApiResponseDto
		ApiResponseDto<LoginResult> response = new ApiResponseDto<>(LocalDateTime.now(), HttpStatus.OK.value(),
				result, httpRequest.getRequestURI());

		return ResponseEntity.ok(response);
	}
	//
}