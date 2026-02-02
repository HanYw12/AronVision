package com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle;

import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;

public interface ActualizarHistoriaDetalleCasoUso {
    HistoriaDetalle ejecutar(Long id, HistoriaDetalle d);
}