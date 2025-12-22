package com.pisip.hanvision.presentacion.dto;

import java.time.LocalDateTime;

public class ApiResponseDto<T> {
	private LocalDateTime timestamp;
	private int status;
	private T message;
	private String path;

	public ApiResponseDto(LocalDateTime timestamp, int status, T message, String path) {
		this.timestamp = timestamp;
		this.status = status;
		this.message = message;
		this.path = path;
	}
}
