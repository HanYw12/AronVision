package com.pisip.hanvision.infraestructura.configuracion;

import com.pisip.hanvision.aplicacion.casouso.entrada.UsuarioRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UsuarioJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.UsuarioSpringDataJpaRepository;

public class ConfiguracionGeneral {

    public UsuarioRepositorio UsuarioRepositorioAdaptador(UsuarioSpringDataJpaRepository repo,
            UsuarioJpaMapper mapper) {
        return UsuarioRepositorioAdaptador(repo, mapper);
    }
}
