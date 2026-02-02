package com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle;

import com.pisip.hanvision.dominio.entidades.HistoriaDetalle;

public interface BuscarHistoriaDetallePorIdCasoUso {
    HistoriaDetalle ejecutar(Long id);
}
