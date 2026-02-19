package com.pisip.hanvision.aplicacion.casouso.impl;

import java.util.Map;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.aplicacion.excepciones.EmailException;
import com.pisip.hanvision.dominio.entidades.Email;
import com.pisip.hanvision.dominio.gateway.EmailGateway;

public class EnviarEmailServiceImpl implements EnviarEmailUseCase {

    private final EmailGateway emailGateway;

    // Constructor injection - Dependencia de la INTERFAZ, no de la implementación
    // concreta
    public EnviarEmailServiceImpl(EmailGateway emailGateway) {
        this.emailGateway = emailGateway;
    }

    @Override
    public void enviarEmailSimple(Email email) throws EmailException {
        // Aquí puedes agregar reglas de negocio:
        // - Logging
        // - Validaciones adicionales
        // - Persistencia en base de datos
        // - Encolamiento

        emailGateway.enviar(email);
    }

    @Override
    public void enviarEmailBienvenida(String destinatario, String nombreUsuario, String passwordTemp)
            throws EmailException {
        Email email = new Email.Builder()
                .destinatario(destinatario)
                .asunto("¡Bienvenido a AronVision!")
                .tipo(Email.TipoEmail.BIENVENIDA)
                .cuerpo(generarHtmlBienvenida(destinatario, nombreUsuario, passwordTemp))
                .parametros(Map.of("nombre", nombreUsuario))
                .build();

        emailGateway.enviar(email);
    }

    private String generarHtmlBienvenida(String destinatario, String nombre, String passwordTemp) {
        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>Bienvenido a AronVision</title>
                </head>
                <body style="font-family: Arial, sans-serif; line-height: 1.6; color: #333; margin: 0; padding: 20px;">
                    <div style="max-width: 600px; margin: 0 auto; background: #fff; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
                        <div style="background: #2563eb; color: white; padding: 20px; border-radius: 8px 8px 0 0; text-align: center;">
                            <h1 style="margin: 0; font-size: 24px;">AronVision</h1>
                        </div>
                        <div style="padding: 30px;">
                            <h2 style="color: #1e40af; margin-top: 0;">¡Bienvenido, %s!</h2>
                            <p style="font-size: 16px;">Tu cuenta ha sido creada exitosamente.</p>
                            <div style="background: #f3f4f6; padding: 15px; border-radius: 6px; margin: 20px 0;">
                                <p style="margin: 0;"><strong>📧 Email:</strong> %s</p>
                            </div>
                            <p>Ya puedes acceder al sistema ingresa con tu contraseña temporal: %s</p>
                            <div style="text-align: center; margin: 30px 0;">
                                <a href="http://localhost:8080/login"
                                   style="background: #2563eb; color: white; padding: 12px 30px;
                                          text-decoration: none; border-radius: 6px; font-weight: bold;
                                          display: inline-block;">
                                    Iniciar Sesión
                                </a>
                            </div>
                            <hr style="border: none; border-top: 1px solid #e5e7eb; margin: 20px 0;">
                            <p style="color: #6b7280; font-size: 14px;">
                                Saludos,<br>
                                <strong>El equipo de AronVision</strong>
                            </p>
                        </div>
                        <div style="background: #f9fafb; padding: 15px; text-align: center; border-radius: 0 0 8px 8px;">
                            <p style="color: #9ca3af; font-size: 12px; margin: 0;">
                                © 2026 AronVision. Todos los derechos reservados.
                            </p>
                        </div>
                    </div>
                </body>
                </html>
                """
                .formatted(nombre, destinatario, passwordTemp);
    }
}