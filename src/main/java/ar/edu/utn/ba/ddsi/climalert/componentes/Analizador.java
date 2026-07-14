package ar.edu.utn.ba.ddsi.climalert.componentes;

import ar.edu.utn.ba.ddsi.climalert.entities.CondicionClimatica;
import ar.edu.utn.ba.ddsi.climalert.notificaciones.TipoDeAlerta;
import ar.edu.utn.ba.ddsi.climalert.services.Email;
import org.springframework.stereotype.Component;

@Component
public class Analizador {

  private final Email emailService;

  public Analizador(Email emailService){
    this.emailService = emailService;
  }

  public void analizarCondiciones(CondicionClimatica condicion) {
    if(condicion.getTemperatura() > 35) {
      emailService.enviar(TipoDeAlerta.TEMPERATURA_ELEVADA, condicion);
    }

    if(condicion.getHumedad() != null && condicion.getHumedad() > 60){
      emailService.enviar(TipoDeAlerta.HUMEDAD_ELEVADA, condicion);
    }
  }
}
