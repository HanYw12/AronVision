package com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria;

import com.pisip.hanvision.dominio.entidades.TipoHistoria;

public interface ActualizarTipoHistoriaCasoUso {
    TipoHistoria ejecutar(Long id, TipoHistoria t);
}