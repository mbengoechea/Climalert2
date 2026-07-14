package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.entities.CondicionClimatica;
import ar.edu.utn.ba.ddsi.climalert.notificaciones.TipoDeAlerta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class Email {

  private final JavaMailSender mailSender;

  @Value("${spring.mail.username}")
  private String remitente;

  @Value("${app.notificaciones.destinatarios}")
  private String[] destinatarios;

  public Email(JavaMailSender mailSender){
    this.mailSender = mailSender;
  }

  public void enviar(TipoDeAlerta tipo, CondicionClimatica condicion){
    try{
      SimpleMailMessage mensaje = new SimpleMailMessage();

      mensaje.setFrom(this.remitente);
      mensaje.setTo(this.destinatarios);
      mensaje.setSubject("⚠️ ALERTA CLIMÁTICA DETECTADA: " + tipo.name());

      String introduccion = switch (tipo) {
        case TEMPERATURA_ELEVADA -> "Atención: Se ha registrado una temperatura superior al umbral permitido.";
        case HUMEDAD_ELEVADA     -> "Atención: La humedad actual supera los niveles máximos tolerables.";
      };

      String cuerpoMensaje = """
            %s
            
            📊 Datos registrados en %s:
            -------------------------------------
            🌡️ Temperatura: %.1f °C
            💧 Humedad: %d%%
            📅 Fecha: %s
            ⏰ Hora: %s
            -------------------------------------
            """.formatted(
          introduccion,
          condicion.getUbicacion(),
          condicion.getTemperatura(),
          condicion.getHumedad(),
          condicion.getFecha(),
          condicion.getHora()
      );

      mensaje.setText(cuerpoMensaje);

      mailSender.send(mensaje);
      System.out.println("📧 Correo real enviado con éxito para la alerta: " + tipo);

    } catch (Exception e) {
      System.err.println("❌ Error crítico al intentar enviar el correo: " + e.getMessage());
    }
  }
}
