package com.pisip.hanvision.aplicacion.casouso.entrada.role;

import com.pisip.hanvision.dominio.entidades.Role;

public interface ActualizarRoleCasoUso {
    Role ejecutar(Long id, Role role);
}