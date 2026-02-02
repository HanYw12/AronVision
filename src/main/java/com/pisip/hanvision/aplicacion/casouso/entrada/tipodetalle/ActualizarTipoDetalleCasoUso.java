package com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle;

import com.pisip.hanvision.dominio.entidades.TipoDetalle;

public interface ActualizarTipoDetalleCasoUso {
    TipoDetalle ejecutar(Long id, TipoDetalle t);
}