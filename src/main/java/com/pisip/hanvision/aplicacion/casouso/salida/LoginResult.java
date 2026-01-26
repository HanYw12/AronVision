package com.pisip.hanvision.aplicacion.casouso.salida;

public class LoginResult {
	private boolean exitoso;
	private String token;
	private String mensaje;

	public LoginResult(boolean exitoso, String token, String mensaje) {
		this.exitoso = exitoso;
		this.token = token;
		this.mensaje = mensaje;
	}

	public boolean isExitoso() {
		return exitoso;
	}

	public void setExitoso(boolean exitoso) {
		this.exitoso = exitoso;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	
	

}
