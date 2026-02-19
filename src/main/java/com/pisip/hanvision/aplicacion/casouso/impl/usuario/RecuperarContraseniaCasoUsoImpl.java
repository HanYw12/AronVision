package com.pisip.hanvision.aplicacion.casouso.impl.usuario;

import java.security.SecureRandom;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.RecuperarContraseniaCasoUso;
import com.pisip.hanvision.aplicacion.excepciones.ReglaNegocioException;
import com.pisip.hanvision.dominio.entidades.Usuario;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;
import com.pisip.hanvision.presentacion.dto.request.RecuperarContraseniaDto;

public class RecuperarContraseniaCasoUsoImpl implements RecuperarContraseniaCasoUso {
    private final UsuarioRepositorio usuarioRepositorio;
    private final EnviarEmailUseCase enviarEmailUseCase;
    private final PasswordEncoderPort passwordEncoder;

    public RecuperarContraseniaCasoUsoImpl(UsuarioRepositorio usuarioRepositorio, EnviarEmailUseCase enviarEmailUseCase,
            PasswordEncoderPort passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.enviarEmailUseCase = enviarEmailUseCase;
        this.passwordEncoder = passwordEncoder;
    }

    public void ejecutar(RecuperarContraseniaDto usuario) {
        Usuario usuarioPassNew = usuarioRepositorio.buscarPorUsername(usuario.getUsername())
                .orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado"));
        String pass = generarToken();

        usuarioPassNew.setPasswordHash(passwordEncoder.encode(pass));
        usuarioPassNew.setFirstLogin(true);
        usuarioRepositorio.guardar(usuarioPassNew);
        enviarEmailUseCase.enviarEmailBienvenida(usuarioPassNew.getEmail(), usuarioPassNew.getUsername(),
                pass);
    }

    private static final String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random = new SecureRandom();

    public static String generarToken() {
        StringBuilder token = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            int index = random.nextInt(CARACTERES.length());
            token.append(CARACTERES.charAt(index));
        }
        return token.toString();
    }
}
