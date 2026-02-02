package com.pisip.hanvision.presentacion.dto.response;

import java.time.LocalDateTime;

public class ApiResponseDto<T> {
	public LocalDateTime timestamp;
	public int status;
	public T message;
	public String path;

	public ApiResponseDto(LocalDateTime timestamp, int status, T message, String path) {
		this.timestamp = timestamp;
		this.status = status;
		this.message = message;
		this.path = path;
	}
}
