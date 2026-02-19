package com.pisip.hanvision.infraestructura.configuracion;

import java.util.Properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.aplicacion.casouso.impl.EnviarEmailServiceImpl;
import com.pisip.hanvision.dominio.gateway.EmailGateway;
import com.pisip.hanvision.infraestructura.adapters.email.SpringEmailGateway;

@Configuration
public class EmailConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.mail")
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        // Configuración SMTP (estos valores vienen de application.properties)
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");

        // Timeouts para no bloquear hilos [citation:10]
        props.put("mail.smtp.connectiontimeout", "5000");
        props.put("mail.smtp.timeout", "3000");
        props.put("mail.smtp.writetimeout", "5000");

        return mailSender;
    }

    @Bean
    public EmailGateway emailGateway(JavaMailSender javaMailSender) {
        // 🔹 IGUAL que tus adaptadores: new Adaptador(repo, mapper)
        return new SpringEmailGateway(javaMailSender);
    }

    @Bean
    public EnviarEmailUseCase enviarEmailUseCase(EmailGateway emailGateway) {
        // 🔹 IGUAL que tus servicios: new ServicioImpl(gateway)
        return new EnviarEmailServiceImpl(emailGateway);
    }
}