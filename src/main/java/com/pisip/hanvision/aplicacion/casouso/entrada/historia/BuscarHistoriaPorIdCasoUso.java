package com.pisip.hanvision.aplicacion.casouso.entrada.historia;

import com.pisip.hanvision.dominio.entidades.Historia;

public interface BuscarHistoriaPorIdCasoUso {
    Historia ejecutar(Long id);
}