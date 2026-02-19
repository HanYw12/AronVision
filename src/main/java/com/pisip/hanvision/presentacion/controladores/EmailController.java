package com.pisip.hanvision.presentacion.controladores;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.dominio.entidades.Email;
import com.pisip.hanvision.presentacion.dto.request.EmailRequestDto;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final EnviarEmailUseCase enviarEmailUseCase;

    public EmailController(EnviarEmailUseCase enviarEmailUseCase) {
        this.enviarEmailUseCase = enviarEmailUseCase;
    }

    @PostMapping("/enviar")
    public ResponseEntity<Void> enviarEmail(@RequestBody EmailRequestDto request) {
        Email email = new Email.Builder()
                .destinatario(request.getDestinatario())
                .asunto(request.getAsunto())
                .cuerpo(request.getCuerpo() != null ? request.getCuerpo() : "")
                .tipo(Email.TipoEmail.SIMPLE)
                .build();

        enviarEmailUseCase.enviarEmailSimple(email);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/bienvenida/{destinatario}")
    public ResponseEntity<Void> enviarBienvenida(@PathVariable String destinatario,
            @RequestParam String nombre) {
        // enviarEmailUseCase.enviarEmailBienvenida(destinatario, nombre);
        return ResponseEntity.ok().build();
    }
}