package com.pisip.hanvision.infraestructura.adapters.email;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import com.pisip.hanvision.aplicacion.excepciones.EmailException;
import com.pisip.hanvision.dominio.entidades.Email;
import com.pisip.hanvision.dominio.gateway.EmailGateway;

import jakarta.mail.internet.MimeMessage;

@Component
public class SpringEmailGateway implements EmailGateway {

    private static final Logger logger = LoggerFactory.getLogger(SpringEmailGateway.class);
    private final JavaMailSender mailSender;

    public SpringEmailGateway(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviar(Email email) throws EmailException {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(email.getDestinatario());
            helper.setSubject(email.getAsunto());

            // 🔹 Determinar si el contenido es HTML
            boolean esHtml = email.getTipo() != null &&
                    (email.getTipo() == Email.TipoEmail.HTML ||
                            email.getTipo() == Email.TipoEmail.BIENVENIDA ||
                            email.getTipo() == Email.TipoEmail.RECUPERAR_CONTRASENA);

            helper.setText(email.getCuerpo(), esHtml);

            mailSender.send(message);
            logger.info("✅ Email enviado a: {}", email.getDestinatario());

        } catch (Exception e) {
            logger.error("❌ Error enviando email: {}", e.getMessage());
            throw new EmailException("Falló el envío del correo", e);
        }
    }

}