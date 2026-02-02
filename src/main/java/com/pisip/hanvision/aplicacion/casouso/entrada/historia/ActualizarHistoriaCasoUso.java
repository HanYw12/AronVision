package com.pisip.hanvision.aplicacion.casouso.entrada.historia;

import com.pisip.hanvision.dominio.entidades.Historia;

public interface ActualizarHistoriaCasoUso {
    Historia ejecutar(Long id, Historia h);
}