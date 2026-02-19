package com.pisip.hanvision.dominio.entidades;

public class CambioContrasenia {
    private Long idUsuario;
    private String password;
    private String passwordTemp;

    public CambioContrasenia() {
    }

    public CambioContrasenia(Long idUsuario, String password, String passwordTemp) {
        this.idUsuario = idUsuario;
        this.password = password;
        this.passwordTemp = passwordTemp;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordTemp() {
        return passwordTemp;
    }

    public void setPasswordTemp(String passwordTemp) {
        this.passwordTemp = passwordTemp;
    }

}
