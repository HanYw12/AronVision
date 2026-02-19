package com.pisip.hanvision.dominio.entidades;

import java.util.Map;
import java.util.Objects;

public class Email {
    private final String destinatario;
    private final String asunto;
    private final String cuerpo;
    private final TipoEmail tipo;
    private final Map<String, Object> parametros;

    private Email(Builder builder) {
        this.destinatario = builder.destinatario;
        this.asunto = builder.asunto;
        this.cuerpo = builder.cuerpo;
        this.tipo = builder.tipo;
        this.parametros = builder.parametros;
    }

    // Getters
    public String getDestinatario() {
        return destinatario;
    }

    public String getAsunto() {
        return asunto;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public TipoEmail getTipo() {
        return tipo;
    }

    public Map<String, Object> getParametros() {
        return parametros;
    }

    // Builder
    public static class Builder {
        private String destinatario;
        private String asunto;
        private String cuerpo;
        private TipoEmail tipo = TipoEmail.SIMPLE;
        private Map<String, Object> parametros;

        public Builder destinatario(String destinatario) {
            if (destinatario == null || destinatario.isBlank()) {
                throw new IllegalArgumentException("El destinatario no puede estar vacío");
            }
            this.destinatario = destinatario;
            return this;
        }

        public Builder asunto(String asunto) {
            this.asunto = Objects.requireNonNull(asunto, "El asunto es requerido");
            return this;
        }

        public Builder cuerpo(String cuerpo) {
            this.cuerpo = cuerpo;
            return this;
        }

        public Builder tipo(TipoEmail tipo) {
            this.tipo = tipo;
            return this;
        }

        public Builder parametros(Map<String, Object> parametros) {
            this.parametros = parametros;
            return this;
        }

        public Email build() {
            Objects.requireNonNull(destinatario, "Destinatario requerido");
            Objects.requireNonNull(asunto, "Asunto requerido");
            return new Email(this);
        }
    }

    public enum TipoEmail {
        SIMPLE, HTML, BIENVENIDA, RECUPERAR_CONTRASENA
    }
}